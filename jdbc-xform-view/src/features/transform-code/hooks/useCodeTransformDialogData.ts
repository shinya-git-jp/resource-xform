import React from "react";
import { useSettingStore } from "../../../store/setting-store";
import { useInputStore } from "../../../store/input-code-store";
import * as yaml from 'js-yaml';
import { http } from "../../../config/http";
import { convertToApiCode } from "../../../services/transform-service";
import { Buffer } from "buffer";

  
let currentPage = 1;
let itemsPerPage = 10;
let containerState = [];
let wehereContainerState = [];

export const useCodeTransformDialogData = () => {
    const setting = useSettingStore((state: { setting: Setting }) => state.setting);
    const [transformEncoding, setTransformEncoding] = React.useState<string>(setting.transform.encoding);
    const [forceAliasColumn, setForceAliasColumn] = React.useState<boolean>(setting.transform.forceAliasColumn);
    const [queryMode, setQueryMode] = React.useState<string>(setting.transform.entityQuery);
    const [useForeignKey, setUseForeignKey] = React.useState<boolean>(setting.transform.useForeignKey);
    const [useExpMap, setUseExpMap] = React.useState<boolean>(setting.transform.useExpMap);
    const scripts = useInputStore((state: {scripts: Array<Script>}) => {return state.scripts});
    const [applyTarget, setApplyTarget] = React.useState<TransformOutput>(null);
    const [finalArray, setFinalArray] = React.useState([]);
    const [jsonArray, setJsonArray] = React.useState([]);
    const [isConverted, setIsConverted] = React.useState<boolean>(false);
    const [processBarLabel, setProcessBarLabel] = React.useState<string>('処理中...');
    const [processBar, setProcessBar] = React.useState<boolean>(false);
	const [openSettingDialog, setOpenSettingDialog] = React.useState<boolean>(false);
    const [isCompleted, setIsComplete] = React.useState<boolean>(false)
    const [isConvertButtonDisabled] = React.useState<boolean>(true);

    const globalSetting = useSettingStore((state: {globalSetting: Setting}) => {return state.globalSetting});
    const convertScriptToApiCode = async () => {
        setIsConverted(true);
        setProcessBarLabel("変換中。。。");
        setProcessBar(true);
        document.getElementById("jsonDisplay").style.display = "none";
        document.getElementById("loading").style.display = "block";
        const tempJsonArray = [...scripts];
        const result = []
        let count : number = 0;
        currentPage = 1;
        displayPagination([]);
        displayPageInfo([]);
        const promises = tempJsonArray.map(async (json: Script) => {
            try {
                const apiCodes = await convertToApiCode({
                    script: json.sqlScript,
                    crudType: json.crudType,
                    description: json.description,
                    entities: json.entities,
                    whereColumns: json.whereColumns,
                    selectColumns: json.selectColumns
                }, globalSetting)
                if (apiCodes) {
                    result.push({
                        ...apiCodes,
                        id: json.id,
                        input: json
                    });
                    count += 1;
                    document.getElementById("jsonDisplay").style.display = "block";
                    document.getElementById("loading").style.display = "none";
                    setProcessBarLabel("変換中(" + count + " 件の変換は完了しました)。。。");
                    setJsonArray(Array.from(result.values()).map((value) => value));
                }
            } catch (error) {
                console.log(error)
            }
        });
        await Promise.all(promises);
        setProcessBar(false);
        setJsonArray(Array.from(result.values()).map((value) => value));
    }
    const displayJSON = (jsonArray) => {
        const displayElement = document.getElementById('jsonDisplay');
        displayElement.innerHTML = ''; 

        const start = (currentPage - 1) * itemsPerPage;
        const end = start + itemsPerPage;
        const paginatedArray = jsonArray.slice(start, end);
        paginatedArray.forEach((obj: TransformOutput) => {
            const container = document.createElement('div');
            container.className = 'json-container';
            const html = `
                ${obj.description}
            `;
			container.innerHTML = html;
            displayElement.appendChild(container);
        });

        displayPagination(jsonArray);
        displayPageInfo(jsonArray);
    }
const replaceApiCode = (html: string, objIndex: number, itemIndex: number, apiType: string, paginatedArray: Array<TransformOutput>, crudType: string) => {
		const codeWhere = paginatedArray[objIndex].apiCodes[apiType+"-WHERE"];
		const codeWherePK = paginatedArray[objIndex].apiCodes[apiType+"-WHERE_PK"];
		const codeWhereUK = paginatedArray[objIndex].apiCodes[apiType+"-WHERE_UK"];
		const code = paginatedArray[objIndex].apiCodes[apiType];
		
		if (code != undefined) {
			return html.replace('{item'+itemIndex+'}', `
				<div class="json-item">
					<span class="json-label">${replaceToCamelCase(apiType)}:</span> 
					<span class="json-value">
						<pre><span id="apiCode-${objIndex}-${itemIndex}">${filterLtGt(code)}</span></pre>
					</span>
					<span class="json-copy-button">
						<button class="copy-btn" id="apiCode-${objIndex}-${itemIndex}">
							<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-clipboard" viewBox="0 0 16 16">
								<path d="M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z"/>
								<path d="M5.5 1.5h-1v1h1v-1z"/>
							</svg>
								コピー
						</button>
					</span>
				</div>
			`);
		} else if (codeWhere != undefined || codeWherePK != undefined || codeWhereUK != undefined) {
			let apiCodeHtml = `<div class="json-item" style="display: flex; flex-direction: row;">
					<span class="json-label" >${replaceToCamelCase(apiType)}:  `;
			if (codeWhere != undefined) {
                if (wehereContainerState.includes(`where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}`)) {
                    apiCodeHtml += `<div class="checkbox-container">
							<div class="checkbox-wrapper-4">
							  <input class="inp-cbx" id="where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox" type="checkbox"/>
							  <label class="cbx" for="where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox"><span>
							  <svg width="12px" height="10px">
								<use xlink:href="#check-4"></use>
							  </svg></span><span>where</span></label>
							  <svg class="inline-svg">
								<symbol id="check-4" viewbox="0 0 12 10">
								  <polyline points="1.5 6 4.5 9 10.5 1"></polyline>
								</symbol>
							  </svg>
							</div>
						  </div>`;
                } else {
                    apiCodeHtml += `<div class="checkbox-container">
                    <div class="checkbox-wrapper-4">
                      <input class="inp-cbx" id="where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox" type="checkbox" checked/>
                      <label class="cbx" for="where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox"><span>
                      <svg width="12px" height="10px">
                        <use xlink:href="#check-4"></use>
                      </svg></span><span>where</span></label>
                      <svg class="inline-svg">
                        <symbol id="check-4" viewbox="0 0 12 10">
                          <polyline points="1.5 6 4.5 9 10.5 1"></polyline>
                        </symbol>
                      </svg>
                    </div>
                  </div>`;
                }
				
		   }
			if (codeWherePK != undefined) {
                if (wehereContainerState.includes(`wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}`)) {
                    apiCodeHtml += `<div class="checkbox-container">
							<div class="checkbox-wrapper-4">
							  <input class="inp-cbx" id="wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox" type="checkbox"/>
							  <label class="cbx" for="wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox"><span>
							  <svg width="12px" height="10px">
								<use xlink:href="#check-5"></use>
							  </svg></span><span>wherePK</span></label>
							  <svg class="inline-svg">
								<symbol id="check-5" viewbox="0 0 12 10">
								  <polyline points="1.5 6 4.5 9 10.5 1"></polyline>
								</symbol>
							  </svg>
							</div>
						  </div>`;
                } else {
                    apiCodeHtml += `<div class="checkbox-container">
                    <div class="checkbox-wrapper-4">
                      <input class="inp-cbx" id="wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox" type="checkbox" checked/>
                      <label class="cbx" for="wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox"><span>
                      <svg width="12px" height="10px">
                        <use xlink:href="#check-5"></use>
                      </svg></span><span>wherePK</span></label>
                      <svg class="inline-svg">
                        <symbol id="check-5" viewbox="0 0 12 10">
                          <polyline points="1.5 6 4.5 9 10.5 1"></polyline>
                        </symbol>
                      </svg>
                    </div>
                  </div>`;
                }
				
			}
			if (codeWhereUK != undefined) {	
                if (wehereContainerState.includes(`whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}`)) {
                    apiCodeHtml += `<div class="checkbox-container">
                                <div class="checkbox-wrapper-4">
                                <input class="inp-cbx" id="whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox" type="checkbox"/>
                                <label class="cbx" for="whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox"><span>
                                <svg width="12px" height="10px">
                                    <use xlink:href="#check-6"></use>
                                </svg></span><span>whereUK</span></label>
                                <svg class="inline-svg">
                                    <symbol id="check-6" viewbox="0 0 12 10">
                                    <polyline points="1.5 6 4.5 9 10.5 1"></polyline>
                                    </symbol>
                                </svg>
                                </div>
                            </div>`;
                } else {
                    apiCodeHtml += `<div class="checkbox-container">
                        <div class="checkbox-wrapper-4">
                        <input class="inp-cbx" id="whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox" type="checkbox" checked/>
                        <label class="cbx" for="whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox"><span>
                        <svg width="12px" height="10px">
                            <use xlink:href="#check-6"></use>
                        </svg></span><span>whereUK</span></label>
                        <svg class="inline-svg">
                            <symbol id="check-6" viewbox="0 0 12 10">
                            <polyline points="1.5 6 4.5 9 10.5 1"></polyline>
                            </symbol>
                        </svg>
                        </div>
                    </div>`;
                }
			}
			apiCodeHtml += `</span>
					<div class="api-code-container" >`;
			if (codeWhere != undefined) {
                let whereDisplayStatus = "flex";
                if (wehereContainerState.includes(`where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}`)) {
                    whereDisplayStatus = "none";
                }
				apiCodeHtml += `<div style="display: `+whereDisplayStatus+`; flex-direction: row; padding: 10px 0px;" id="where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}">
							<div class="json-label" >where: </div>
							<span class="json-value" >
								<pre><span id="apiCode-${objIndex}-${itemIndex}-where">${filterLtGt(codeWhere)}</span></pre>
							</span>
							<div class="json-copy-button">
								<button class="copy-btn" id="apiCode-${objIndex}-${itemIndex}-where">
									<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-clipboard" viewBox="0 0 16 16">
										<path d="M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z"/>
										<path d="M5.5 1.5h-1v1h1v-1z"/>
									</svg>
									コピー
								</button>
							</div>
						</div>`;
			}
			if (codeWherePK != undefined) {
                let whereDisplayStatus = "flex";
                if (wehereContainerState.includes(`wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}`)) {
                    whereDisplayStatus = "none";
                }
				apiCodeHtml += `<div style="display: `+whereDisplayStatus+`; flex-direction: row; padding: 10px 0px;" id="wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}">
							<div class="json-label" >wherePK: </div>
							<span class="json-value">
								<pre><span id="apiCode-${objIndex}-${itemIndex}-wherePK">${filterLtGt(codeWherePK)}</span></pre>
							</span>
							<div class="json-copy-button">
								<button class="copy-btn" id="apiCode-${objIndex}-${itemIndex}-wherePK">
									<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-clipboard" viewBox="0 0 16 16">
										<path d="M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z"/>
										<path d="M5.5 1.5h-1v1h1v-1z"/>
									</svg>
									コピー
								</button>
							</div>
						</div>`;
			}
			if (codeWhereUK != undefined) {
                let whereDisplayStatus = "flex";
                if (wehereContainerState.includes(`whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}`)) {
                    whereDisplayStatus = "none";
                }
				apiCodeHtml += `<div style="display: `+whereDisplayStatus+`; flex-direction: row; padding: 10px 0px;" id="whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}">
							<div class="json-label" >whereUK: </div>
							<span class="json-value">
								<pre><span id="apiCode-${objIndex}-${itemIndex}-whereUK">${filterLtGt(codeWhereUK)}</span></pre>
							</span>
							<div class="json-copy-button"	>
								<button class="copy-btn" id="apiCode-${objIndex}-${itemIndex}-whereUK">
									<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-clipboard" viewBox="0 0 16 16">
										<path d="M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z"/>
										<path d="M5.5 1.5h-1v1h1v-1z"/>
									</svg>
									コピー
								</button>
							</div>
						</div>`;
			}
			apiCodeHtml += `</div>
			</div>`;
			return html.replace('{item'+itemIndex+'}', apiCodeHtml);
		}
		return html.replace('{item'+itemIndex+'}', "");
	}
    const replaceToCamelCase = (str: string) => {
		return str.toLowerCase().replace(/_./g, match => match.charAt(1).toUpperCase());;
	}
    const toggleDetails = (index: number) =>{
        const container = document.getElementById(`json-${index}`);
        const toggleBtn = container.firstElementChild.firstElementChild.firstElementChild;
        const details = document.getElementById(`details-${index}`);
        if (details.classList.contains('hidden')) {
            containerState.push(index);
            details.classList.remove('hidden');
            toggleBtn.innerHTML = '▼';
        } else {
            details.classList.add('hidden');
            containerState = containerState.filter(item => item !== index);
            toggleBtn.innerHTML = '▶';
        }
    }
    // const copyToClipboard = (elementId: string) => {
    //     const textToCopy = document.getElementById(elementId).textContent;
        
    //     navigator.clipboard.writeText(textToCopy).then(() => {
    //         showNotification('Copied to clipboard!');
    //     }).catch(err => {
    //         console.error('Could not copy text: ', err);
    //     });
	// 	event.stopPropagation();
    // }
     const copyToClipboard = (elementId) => {
        const element = document.getElementById(elementId);
        const range = document.createRange();
        range.selectNodeContents(element);

        const selection = window.getSelection();
        selection.removeAllRanges();
        selection.addRange(range);
            // navigator.clipboard.writeText(element.value).then(() => {
            //     showNotification('Copied to clipboard!');
            // }).catch(err => {
            //     console.error('Could not copy text: ', err);
            // });
        alert("CTRL + Cでコピーしてください。");
        event.stopPropagation();
    }
    const showNotification = (message: string) => {
        const notification = document.getElementById('notification');
        notification.textContent = message;
        notification.classList.add('show');
        
        setTimeout(() => {
            notification.classList.remove('show');
        }, 2000);
    }
    function hideWhere(id: string) {
		const display = document.getElementById(id).style.display;
		if (display == "none") {
            wehereContainerState = wehereContainerState.filter(item => item !== id);
			document.getElementById(id).style.display="flex";
		} else {
            wehereContainerState.push(id);
			document.getElementById(id).style.display="none";
		}
	}
    const searchJSON = () => {
        const searchTerm = (document.getElementById('searchByDescription') as HTMLInputElement).value.toLowerCase();
        const typeFilter = (document.getElementById('searchByType') as HTMLInputElement).value;
  	 	currentPage = 1;
        const filteredArray = jsonArray.filter(obj => {
            const descriptionMatch = obj.description.toLowerCase().includes(searchTerm);
            let typeMatch = true;
            if (!isConverted) {
                let tempTypeMatch = false;
                for (const statementType of obj.statementTypes) {
                    if (statementType == typeFilter) {
                        tempTypeMatch = true;
                        break;
                    }
                }
                typeMatch = typeFilter === "" || tempTypeMatch;
            } else {
                typeMatch = typeFilter === "" || obj.type === typeFilter;
            }
            return descriptionMatch && typeMatch;
        });
        if (!isConverted) {
            displayJSON(filteredArray);
        } else {
            processConvertedJsonArray(filteredArray)
        }
    }
    const displayPagination = (filteredArray) => {
        const paginationElement = document.getElementById('pagination');
        paginationElement.innerHTML = ''; 

        const totalPages = Math.ceil(filteredArray.length / itemsPerPage);

        const prevBtn = document.createElement('button');
        prevBtn.className = `pagination-btn ${currentPage === 1 ? 'disabled' : ''}`;
        prevBtn.textContent = '前へ';
        prevBtn.onclick = () => changePage(currentPage - 1, filteredArray);
        paginationElement.appendChild(prevBtn);


        const nextBtn = document.createElement('button');
        nextBtn.className = `pagination-btn ${currentPage >= totalPages  ? 'disabled' : ''}`;
        nextBtn.textContent = '次へ';
        nextBtn.onclick = () => changePage(currentPage + 1, filteredArray);
        paginationElement.appendChild(nextBtn);
    }
    const displayPageInfo = (filteredArray) => {
        const pageInfoElement = document.getElementById('page-info');
        const totalItems = filteredArray.length;
        const start = (currentPage - 1) * itemsPerPage + 1;
        const end = Math.min(currentPage * itemsPerPage, totalItems);
        
		if (start <= end) {
			pageInfoElement.textContent = `${currentPage} / ${Math.ceil(totalItems / itemsPerPage)}ページ（${start}-${end}件 / ${totalItems}件）`;
		} else {
			pageInfoElement.textContent = `0 / ${Math.ceil(totalItems / itemsPerPage)}ページ（0-${end}件 / ${totalItems}件）`;
		}
    }
    const changePage = (newPage, filteredArray) => {
        if (newPage < 1 || newPage > Math.ceil(filteredArray.length / itemsPerPage)) return;
        currentPage = newPage;
        if (!isConverted) {
            displayJSON(filteredArray);
        } else {
            containerState = [];
            wehereContainerState = [];
            processConvertedJsonArray(filteredArray)
        }
    }
    const changePaginationRange = () => {
		itemsPerPage = (Number)((document.getElementById('paginationNumber') as HTMLInputElement).value);
		currentPage = 1;
		searchJSON();
	}

    const handleOpenSettingDialog = (event: MouseEvent) => {
        setOpenSettingDialog(true);
        event.stopPropagation();
    }
    const filterLtGt = (jsonString) => {
        jsonString = jsonString.replace("<?", "< ?");
        jsonString = jsonString.replace(">?", "> ?");
        jsonString = jsonString.replace("<GRecord>", "&lt;GRecord&gt;");
        jsonString = jsonString.replace("Map<String, Object>", "Map&lt;String, Object&gt;");
        return jsonString;
    }
    const downloadFile = async () => {
        setProcessBarLabel("処理中...");
        showLoading();
        let userInput = prompt("ファイル名を入力してください(拡張子を含まない):（デフォルト：output）");

        if (userInput !== null && userInput.trim() !== "") {
            userInput = userInput.trim();
        } else {
            userInput = "output";
        }
        try {
            let jsonString = JSON.stringify(finalArray);
            jsonString = filterLtGt(jsonString);
            const response = await http.get('/template.html');
            let htmlString = await response.data;
            htmlString = htmlString.replace('${json_value}', jsonString);
            const blob = new Blob([htmlString], { type: 'text/html' });
            const link = document.createElement('a');
            link.href = URL.createObjectURL(blob);
            link.download = userInput + ".html";
            link.click();
            hideLoading();
        } catch(error) {
            console.error("Error downloading file:", error);
            hideLoading();
        }
       
        
    }
    const showLoading = () => {
        const overlay = document.getElementById('loadingOverlay');
        if (overlay) {
            overlay.style.display = 'flex';
        }
    }
    const hideLoading = () => {
        const overlay = document.getElementById('loadingOverlay');
        if (overlay) {
            overlay.style.display = 'none';
        }
    }
    const apply = async () => {
        showLoading();
        const setting : Setting = {
            id: null,
            savedName: null,
            transform: {
              encoding: transformEncoding,
              forceAliasColumn: forceAliasColumn,
              entityQuery: queryMode,
              useForeignKey: useForeignKey,
              useExpMap: useExpMap
            },
            savedTime: null
        };
        const result = [...jsonArray];  
        try {
            const data = await convertToApiCode({
                script: applyTarget.input.sqlScript,
                crudType: applyTarget.input.crudType,
                description: applyTarget.input.description,
                entities: applyTarget.input.entities,
                whereColumns: applyTarget.input.whereColumns,
                selectColumns: applyTarget.input.selectColumns
            }, setting);
            
            if (data) {
                result.filter((item, index) => {
                    if (item.description === data.description && item.type === data.type) { 
                        result[index] = {
                            ...data,
                            id: applyTarget.id,
                            input: applyTarget.input
                        };
                    }
                });

                setJsonArray(Array.from(result.values()).map((value) => value));
            }
        } catch (error) {
            console.log(error)
        }
        setTransformEncoding(setting.transform.encoding);
        setForceAliasColumn(setting.transform.forceAliasColumn);
        setQueryMode(setting.transform.entityQuery);
        setUseForeignKey(setting.transform.useForeignKey);
        setUseExpMap(setting.transform.useExpMap);
        hideLoading();
    }
    
    const processConvertedJsonArray = async (array: Array<TransformOutput>) => {
        const displayElement = document.getElementById('jsonDisplay');
        displayElement.innerHTML = ''; 

        const start = (currentPage - 1) * itemsPerPage;
        const end = start + itemsPerPage;
        const paginatedArray = array.slice(start, end);
        displayPagination(array);
        displayPageInfo(array);
        for (let index = 0; index < paginatedArray.length; index++) {
            const obj = paginatedArray[index];
            const container = document.createElement('div');
            container.className = 'json-container';
           
            container.id = `json-${index}`;
			container.onclick = () => toggleDetails(index);
            let html = '';
            if (!containerState.includes(index)) {
                html = `
                <div class="json-header">
                    <div class="Json-header-title">
                        <span>▶</span>
                        ${obj.description} / ${obj.type}
                    </div>
                    <span style="display: flex; flex-direction: row;">
                        <span>
                            <button class="setting-btn" style="margin-right:10px;">
                                <svg width="16" height="16" fill="white" viewBox="0 0 24 24">
                                    <path d="M19.14 12.94c.04-.3.06-.61.06-.94 0-.32-.02-.64-.07-.94l2.03-1.58c.18-.14.23-.41.12-.61l-1.92-3.32c-.12-.22-.37-.29-.59-.22l-2.39.96c-.5-.38-1.03-.7-1.62-.94l-.36-2.54c-.04-.24-.24-.41-.48-.41h-3.84c-.24 0-.43.17-.47.41l-.36 2.54c-.59.24-1.13.57-1.62.94l-2.39-.96c-.22-.08-.47 0-.59.22L2.74 8.87c-.12.21-.08.47.12.61l2.03 1.58c-.05.3-.09.63-.09.94s.02.64.07.94l-2.03 1.58c-.18.14-.23.41-.12.61l1.92 3.32c.12.22.37.29.59.22l2.39-.96c.5.38 1.03.7 1.62.94l.36 2.54c.05.24.24.41.48.41h3.84c.24 0 .44-.17.47-.41l.36-2.54c.59-.24 1.13-.56 1.62-.94l2.39.96c.22.08.47 0 .59-.22l1.92-3.32c.12-.22.07-.47-.12-.61zM12 15.6c-1.98 0-3.6-1.62-3.6-3.6s1.62-3.6 3.6-3.6 3.6 1.62 3.6 3.6-1.62 3.6-3.6 3.6"></path>
                                </svg>
                                設定
                            </button>
                        </span>
                    <span>
                </div>
                <div id="details-${index}" class="json-details hidden" onclick="event.stopPropagation();">
                <div class="apiCode"> <b>SQLスクリプト</b> <br> <span class='subtitleLabel'>変換前のSQLスクリプト</span></div>
                    <div class="json-item">
                        <span class="json-label">SQLスクリプト:</span> 
                        <span class="json-value">
                            <span id="sqlScript-${index}">${obj.sqlScript}</span>
                        </span>
						<span class="json-copy-button">
							<button class="copy-btn" id="sqlScript-${index}">
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-clipboard" viewBox="0 0 16 16">
                                    <path d="M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z"/>
                                    <path d="M5.5 1.5h-1v1h1v-1z"/>
                                </svg>
                                コピー
                            </button>
						</span>
                    </div>
					<div class="apiCode"> <b>APIコード</b> <br> <span class='subtitleLabel'>変換後のgef-jdbc apiコード</span></div>
					{item1}
					{item2}
					{item3}
                </div>
            `;
            } else {
                html = `
                <div class="json-header">
                    <div class="Json-header-title">
                        <span>▼</span>
                        ${obj.description} / ${obj.type}
                    </div>
                    <span style="display: flex; flex-direction: row;">
                        <span>
                            <button class="setting-btn" style="margin-right:10px;">
                                <svg width="16" height="16" fill="white" viewBox="0 0 24 24">
                                    <path d="M19.14 12.94c.04-.3.06-.61.06-.94 0-.32-.02-.64-.07-.94l2.03-1.58c.18-.14.23-.41.12-.61l-1.92-3.32c-.12-.22-.37-.29-.59-.22l-2.39.96c-.5-.38-1.03-.7-1.62-.94l-.36-2.54c-.04-.24-.24-.41-.48-.41h-3.84c-.24 0-.43.17-.47.41l-.36 2.54c-.59.24-1.13.57-1.62.94l-2.39-.96c-.22-.08-.47 0-.59.22L2.74 8.87c-.12.21-.08.47.12.61l2.03 1.58c-.05.3-.09.63-.09.94s.02.64.07.94l-2.03 1.58c-.18.14-.23.41-.12.61l1.92 3.32c.12.22.37.29.59.22l2.39-.96c.5.38 1.03.7 1.62.94l.36 2.54c.05.24.24.41.48.41h3.84c.24 0 .44-.17.47-.41l.36-2.54c.59-.24 1.13-.56 1.62-.94l2.39.96c.22.08.47 0 .59-.22l1.92-3.32c.12-.22.07-.47-.12-.61zM12 15.6c-1.98 0-3.6-1.62-3.6-3.6s1.62-3.6 3.6-3.6 3.6 1.62 3.6 3.6-1.62 3.6-3.6 3.6"></path>
                                </svg>
                                設定
                            </button>
                        </span>
                    <span>
                </div>
                <div id="details-${index}" class="json-details" onclick="event.stopPropagation();">
                <div class="apiCode"> <b>SQLスクリプト</b> <br> <span class='subtitleLabel'>変換前のSQLスクリプト</span></div>
                    <div class="json-item">
                        <span class="json-label">SQLスクリプト:</span> 
                        <span class="json-value">
                            <span id="sqlScript-${index}">${obj.sqlScript}</span>
                        </span>
						<span class="json-copy-button">
							<button class="copy-btn" id="sqlScript-${index}">
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-clipboard" viewBox="0 0 16 16">
                                    <path d="M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z"/>
                                    <path d="M5.5 1.5h-1v1h1v-1z"/>
                                </svg>
                                コピー
                            </button>
						</span>
                    </div>
					<div class="apiCode"> <b>API Code</b> <br> <span class='subtitleLabel'>変換後のgef-jdbc apiコード</span></div>
					{item1}
					{item2}
					{item3}
                </div>
            `;   
            }
           
			container.innerHTML = html;
            console.log(obj)
			if (obj.type == "SELECT") {
				html = replaceApiCode(html, index, 1, 'FIND_LIST', paginatedArray, obj.type);
				html = replaceApiCode(html, index, 2, 'FIND_RECORD', paginatedArray, obj.type);
				html = replaceApiCode(html, index, 3, 'FIND_RECORD_SET', paginatedArray, obj.type);
			} else {
				html = replaceApiCode(html, index, 1, 'EXECUTE', paginatedArray, obj.type);
				html = replaceApiCode(html, index, 2, 'EXECUTE_LIST', paginatedArray, obj.type);
				html = replaceApiCode(html, index, 3, 'EXECUTE_BATCH', paginatedArray, obj.type);
			}
            
			container.innerHTML = html;
            Array.from(container.getElementsByClassName("setting-btn")).forEach((element: HTMLButtonElement) => {
                element.addEventListener("click", (event: MouseEvent) => {
                    setApplyTarget(obj);

                    handleOpenSettingDialog(event);
                });
            });
            Array.from(container.getElementsByClassName("copy-btn")).forEach(element => {
                if (element.getAttribute("onclick") == null) {
                    element.addEventListener("click", () => {
                        copyToClipboard(element.id);
                    });
                }
            });
            
            Array.from(container.getElementsByClassName("inp-cbx")).forEach(element => {
                element.addEventListener("change", () => {
                    hideWhere(element.id.replace("-checkbox", ""));
                });
            });

            displayElement.appendChild(container);
           
        }
        displayPagination(array);
        displayPageInfo(array);
        setFinalArray(array);
        setIsComplete(true);
    };
    React.useEffect(()=> {
        processConvertedJsonArray(jsonArray);
    }, [jsonArray]);
    
    React.useEffect(()=> {
        convertScriptToApiCode();
    }, []);
    return {
        transformEncoding,
        setTransformEncoding,
        forceAliasColumn,
        setForceAliasColumn,
        queryMode,
        setQueryMode,
        useForeignKey,
        setUseForeignKey,
        useExpMap,
        setUseExpMap,
        scripts,
        finalArray,
        setFinalArray,
        jsonArray,
        setJsonArray,
        isConverted,
        setIsConverted,
        processBarLabel,
        setProcessBarLabel,
        openSettingDialog,
        setOpenSettingDialog,
        isCompleted,
        setIsComplete,
        isConvertButtonDisabled,
        processBar,
        setProcessBar,
        applyTarget,
        setApplyTarget,
        setting,
        convertScriptToApiCode,
        displayJSON,
        replaceApiCode,
        replaceToCamelCase,
        toggleDetails,
        copyToClipboard,
        showNotification,
        showLoading,
        hideLoading,
        handleOpenSettingDialog,
        downloadFile,
        searchJSON,
        changePaginationRange,
        displayPagination,
        displayPageInfo,
        changePage,
        filterLtGt,
        hideWhere,
        apply
    }
}