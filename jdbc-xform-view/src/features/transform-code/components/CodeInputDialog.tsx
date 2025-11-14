import * as React from 'react';
import Box from '@mui/material/Box';
import Grid from '@mui/material/Grid2';
import { Button, Checkbox, Dialog, IconButton, InputLabel, MenuItem, Select, TextField, Toolbar, Tooltip, Typography } from '@mui/material';
import InfoIcon from '@mui/icons-material/Info';
import { useCodeInputDialogData } from '../hooks/useCodeInputDialogData';
import { Close } from '@mui/icons-material';
import CustomTextField from '../../../components/CustomTextField';
import CustomRadioGroup from '../../../components/CustomRadioGroup';
import CustomSelect from '../../../components/CustomSelect';
import CustomLabel from '../../../components/CustomLabel/CustomLabel';
import Tab from '@mui/material/Tab';
import TabContext from '@mui/lab/TabContext';
import TabList from '@mui/lab/TabList';
import TabPanel from '@mui/lab/TabPanel';

interface InputDialogProps {
    open: boolean;
    initialScript: Script;
    onSubmit: (script: Script) => void;
    onClose: () => void;
}
export const CodeInputDialog: React.FC<InputDialogProps> = ({open, initialScript, onSubmit, onClose}) => {
    const {
        setScript,
        entities,
        settings,
        script
    } = useCodeInputDialogData(initialScript);
    const deleteSelectedEntity = (index: number) => {
        script.entities.splice(index, 1);
        setScript({...script, entities: [...script.entities]});
    }
    const addSelectedEntities = () => {
        const newEntities = [...script.entities, {
            id: "",
            savedName: "",
            name: "",
            phyName: "",
            databaseName: "",
            columns: [],
            uniqueKeys: [],
            foreignKeys: [],
            savedTime: new Date().toISOString()
        }];
        setScript({...script, entities: newEntities});
    }
    const addSelectColumn = () => {
        setScript({...script, selectColumns: [...script.selectColumns, {
            column: "",
            alias: "",
        }]});
    }
    const deleteSelectColumn = (index: number) => {
        script.selectColumns.splice(index, 1);
        setScript({...script, selectColumns: [...script.selectColumns]});
    }
    const addWhereColumn = () => {
        setScript({...script, whereColumns: [...script.whereColumns, {
            column: "",
            trimValue: "",
            trimColumn: "",
            like: "",
            optional: false
        }]})
    }
    const deleteWhereColumn = (index: number) => {
        script.whereColumns.splice(index, 1);
        setScript({...script, whereColumns: [...script.whereColumns]});
    }
    const [tabIndex, setTabIndex] = React.useState('1');
    const handleTabChange = (event: React.SyntheticEvent, newValue: string) => {
    setTabIndex(newValue);
    };
    return (
        <Dialog
            fullScreen
            open={open}
            onClose={onClose}
            >
            <Box sx={{ position: 'relative', backgroundColor: "white", color: "#1b85d1", borderBottom: "solid", borderBottomWidth: "0.5px", borderBottomColor: "black"}}>
                <Toolbar>
                    <IconButton
                    edge="start"
                    color="inherit"
                    onClick={onClose}
                    aria-label="close"
                    >
                    <Close />
                    </IconButton>
                    <Typography sx={{ ml: 2, flex: 1 }} variant="h6" fontWeight="bold" component="div">
                    新しいアイテムを追加する
                    </Typography>
                </Toolbar>
            </Box>
            
            <Box padding="30px" component={"form"} onSubmit={async (e)=> {
                e.preventDefault();
                onSubmit({
                    id: script.id,
                    description: script.description,
                    sqlScript: script.sqlScript,
                    crudType: script.crudType,
                    setting: script.setting,
                    entities: script.entities,
                    selectColumns: script.selectColumns,
                    whereColumns: script.whereColumns
                });
            }}>
                
                <Box textAlign="right" marginBottom={2}>
                    <Button variant="outlined" type="submit" sx={{marginTop: 3}}>保存</Button>
                </Box>
                <Box textAlign="left" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 3}}>
                     <TabContext value={tabIndex}>
                        <Box sx={{ borderBottom: 1, borderColor: 'divider' }}>
                            <TabList onChange={handleTabChange} aria-label="lab API tabs example">
                                <Tab label="変換設定の選択" value="1" />
                                <Tab label="エンティティ情報" value="2" />
                                <Tab label="SELECTカラム情報" value="3" />
                                <Tab label="WHEREカラム情報" value="4" />
                            </TabList>
                        </Box>
                        <TabPanel value="1">
                            <Typography fontWeight={"bold"}>条件情報</Typography>
                                <Box marginTop="10px" textAlign="start">
                                    <CustomTextField
                                        label='デスクリプション：'
                                        useTooltip={true}
                                        tooltipText='スクリプトのデスクリプションを入力してください。'
                                        placeholder='Description'
                                        value={script.description}
                                        onChange={(value) => setScript({...script, description: value})}
                                        ariaLabel='description'
                                        dataTestId='description'
                                    />
                                </Box>
                                <Box marginTop="10px" textAlign="start">
                                    <CustomTextField
                                        label="SQLスクリプト"
                                        useTooltip={true}
                                        tooltipText="SQLスクリプトを入力してください。"
                                        placeholder="SQL Script"
                                        value={script.sqlScript}
                                        onChange={(value) => setScript({...script, sqlScript: value})}
                                        ariaLabel="sqlScript"
                                        dataTestId="sqlScript"
                                    />
                                </Box>
                                <Box marginTop="10px" textAlign="start">
                                    <CustomRadioGroup
                                        label="CRUDタイプ"
                                        useTooltip={true}
                                        tooltipText="CRUDタイプを選択してください。"
                                        value={script.crudType}
                                        onChange={(value) => setScript({...script, crudType: value})}
                                        ariaLabel="crudType"
                                        items={[
                                            { value: "SELECT", label: "SELECT" },
                                            { value: "DELETE", label: "DELETE" },
                                            { value: "UPDATE", label: "UPDATE" },
                                            { value: "INSERT", label: "INSERT" }
                                        ]}
                                        dataTestId="crudType"
                                    />
                                </Box>
                        </TabPanel>
                        <TabPanel value="2">
                            <Box textAlign="start">
                            <Grid container spacing={2}>
                                <Grid size={6}>
                                    <Box paddingTop={1} paddingBottom={1} textAlign="start">
                                        <CustomLabel
                                            label="エンティティ名:"
                                            useTooltip={true}
                                            tooltipText="インプットファイルを読み込むためのエンコーディング。"/>
                                    </Box> 
                                </Grid>
                            </Grid>
                            {script.entities ? script.entities.map((item: Entity, index: number) => (
                                <Grid container spacing={2} marginTop={1}>
                                    <Grid size={6}>
                                        <Select
                                            required
                                            size="small"
                                            displayEmpty
                                            data-testid={"selected-entities-"+index}
                                            value={JSON.stringify(item)}
                                            fullWidth={true}
                                            onChange={(e) => {
                                                let tempEntity = e.target.value;
                                                if (e.target.value == "") {
                                                    tempEntity = null;
                                                }
                                                const entity: Entity = JSON.parse(tempEntity);
                                                script.entities[index] = entity;
                                                setScript({...script, entities: [...script.entities]});
                                            }}
                                        >
                                            <MenuItem disabled value="">
                                                <em>エンティティを選んでください</em>
                                            </MenuItem>
                                            {entities.map((item: Entity) => (
                                                <MenuItem key={item.id} value={JSON.stringify(item)}>
                                                    {item.savedName}
                                                </MenuItem>
                                            ))}
                                        </Select>
                                    </Grid>
                                    <Grid size={6}>
                                        <Button onClick={()=> deleteSelectedEntity(index)} data-testid={"entity-delete-button-"+index}>削除</Button>
                                    </Grid>
                                </Grid>
                            )) : <></>}
                            </Box>
                            <Box textAlign="left" marginTop={2} marginBottom={2}><Button variant="outlined" onClick={addSelectedEntities}>新しいエンティティを追加する  </Button></Box>
                        </TabPanel>
                        <TabPanel value="3">
                            <Grid container spacing={2}>
                                <Grid size={4}>
                                    <Box paddingTop={1} paddingBottom={1} textAlign="start">
                                        <div style={{display: "flex", textAlign: "center"}}>
                                            <InputLabel>カラム: </InputLabel>
                                            <Tooltip title="インプットファイルを読み込むためのエンコーディング。" arrow>
                                                <InfoIcon fontSize='small'></InfoIcon>
                                            </Tooltip>
                                        </div>
                                    </Box>
                                </Grid>
                                <Grid size={4}>
                                    <Box paddingTop={1} paddingBottom={1} textAlign="start">
                                        <div style={{display: "flex", textAlign: "center"}}>
                                            <InputLabel>エイリアス名: </InputLabel>
                                            <Tooltip title="インプットファイルを読み込むためのエンコーディング。" arrow>
                                                <InfoIcon fontSize='small'></InfoIcon>
                                            </Tooltip>
                                        </div>
                                    </Box>
                                </Grid>
                            </Grid>
                                {script.selectColumns.map((selectColumn, index) => 
                                    (
                                        <Grid container spacing={2}>
                                            <Grid size={4}>
                                            <Box paddingBottom={1} textAlign="start">
                                                <Select
                                                    value={JSON.stringify(selectColumn.column)}
                                                    required
                                                    displayEmpty
                                                    size="small"
                                                    fullWidth={true}
                                                    onChange={(e)=> {
                                                        let selectColumn = e.target.value;
                                                        if (e.target.value == "") {
                                                            selectColumn = null;
                                                        }
                                                        const parsedColumn = JSON.parse(selectColumn);
                                                        script.selectColumns[index].column = parsedColumn;
                                                        setScript({...script, selectColumns: [...script.selectColumns]});
                                                    }}
                                                >
                                                    <MenuItem disabled value="">
                                                        <em>カラムを選んでください</em>
                                                    </MenuItem>
                                                    {script.entities.map((entity: Entity) => (
                                                        entity ? 
                                                        entity.columns.map((col: EntityColumn) => (
                                                            <MenuItem key={col.id} value={JSON.stringify(col)}>
                                                                {entity.name + "." + col.columnName}
                                                            </MenuItem>
                                                        )
                                                        ) : <></>
                                                    ))}
                                                </Select>
                                            </Box>
                                            </Grid>
                                            <Grid size={4}>
                                                <Box paddingBottom={1} textAlign="start">
                                                    <TextField
                                                    size="small"
                                                    value={selectColumn.alias}
                                                    onChange={(e) => {
                                                        console.log("alias", e.target.value);
                                                        script.selectColumns[index].alias = e.target.value;
                                                        setScript({...script, selectColumns: [...script.selectColumns]});
                                                    }}
                                                    placeholder='エイリアスカラム'
                                                    fullWidth={true}
                                                    />
                                                </Box>
                                            </Grid>
                                            <Grid size={4}>
                                                <Button onClick={()=>deleteSelectColumn(index)} data-testid={"select-column-delete-button-" + index}>削除</Button>
                                            </Grid>
                                        </Grid>
                                    )
                                )}
                            
                            <Box textAlign="left" marginTop={2} marginBottom={2}><Button variant="outlined" onClick={addSelectColumn}>新しいSelectカラムを追加する  </Button></Box>
                        </TabPanel>
                        <TabPanel value="4">
                            <Box marginTop="10px" textAlign="start">
                                <Grid container spacing={2}>
                                    <Grid size={4}>
                                        <Box paddingTop={1} textAlign="start">
                                            <CustomLabel
                                                label="カラム："
                                                useTooltip={true}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                            />
                                        </Box>
                                    </Grid>
                                    <Grid size={1.5}>
                                        <Box paddingTop={1} textAlign="start">
                                            <CustomLabel
                                                label="Trim(カラム):"
                                                useTooltip={true}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                            />
                                        </Box>
                                    </Grid>
                                    <Grid size={1.5}>
                                        <Box paddingTop={1} textAlign="start">
                                            <CustomLabel
                                                label="Trim(値):"
                                                useTooltip={true}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                            />
                                        </Box>
                                    </Grid>
                                    <Grid size={1.5}>
                                        <Box paddingTop={1} textAlign="start">
                                            <CustomLabel
                                                label="Like:"
                                                useTooltip={true}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                            />
                                        </Box>
                                    </Grid>
                                    <Grid size={1.5}>
                                        <Box paddingTop={1} textAlign="start">
                                            <CustomLabel
                                                label="オプショナル:"
                                                useTooltip={true}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                            />
                                        </Box>
                                    </Grid>
                                </Grid>
                                {
                                    script.whereColumns.map((whereColumn, index)=> (
                                        <Grid container spacing={2} marginTop={1}>
                                            <Grid size={4}>
                                                <CustomSelect
                                                    hideLabel={true}
                                                    dataTestId={"where-column-name-select-"+index}
                                                    value={JSON.stringify(whereColumn.column)}
                                                    ariaLabel={"where-column-name-select-"+index}
                                                    onChange={(value) => {
                                                        let whereColumn = value;
                                                        if (whereColumn == "") {
                                                            whereColumn = null;
                                                        }
                                                        const parsedColumn = JSON.parse(whereColumn);
                                                        script.whereColumns[index].column = parsedColumn;
                                                        setScript({...script, whereColumns: [...script.whereColumns]});
                                                    }}
                                                    options={script.entities.flatMap((entity: Entity) => 
                                                        entity ? entity.columns.map((col: EntityColumn) => ({
                                                            value: JSON.stringify(col),
                                                            label: entity.name + "." + col.columnName
                                                        })) : []
                                                    )}
                                                    defaultOptions={true}
                                                    defaultOptionText="カラムを選んでください"
                                                    />
                                            </Grid>
                                            <Grid size={1.5}>
                                                <CustomSelect
                                                    hideLabel={true}
                                                    value={whereColumn.trimColumn}
                                                    ariaLabel={"where-column-trim-column-"+index}
                                                    onChange={(value) => {
                                                        const whereColumn = value;
                                                        script.whereColumns[index].trimColumn = whereColumn;
                                                        setScript({...script, whereColumns: [...script.whereColumns]});
                                                    }}
                                                    options={[
                                                        { value: "", label: "Trimタイプを選んでください" },
                                                        { value: "BOTH", label: "BOTH" },
                                                        { value: "LEFT", label: "LEFT" },
                                                        { value: "RIGHT", label: "RIGHT" }
                                                    ]}
                                                    dataTestId={"where-column-trim-column-"+index}
                                                />
                                            </Grid>
                                            <Grid size={1.5}>
                                                <CustomSelect
                                                    hideLabel={true}
                                                    ariaLabel={"where-column-trim-value-"+index}
                                                    value={whereColumn.trimValue}
                                                    onChange={(value) => {
                                                        const whereColumn = value;
                                                        script.whereColumns[index].trimValue = whereColumn;
                                                        setScript({...script, whereColumns: [...script.whereColumns]});
                                                    }}
                                                    options={[
                                                        { value: "", label: "Trimタイプを選んでください" },
                                                        { value: "BOTH", label: "BOTH" },
                                                        { value: "LEFT", label: "LEFT" },
                                                        { value: "RIGHT", label: "RIGHT" }
                                                    ]}
                                                    dataTestId={"where-column-trim-value-"+index}
                                                />
                                            </Grid>
                                            <Grid size={1.5}>
                                                <CustomSelect
                                                    hideLabel={true}
                                                    value={whereColumn.like}
                                                    ariaLabel={"where-column-like-"+index}
                                                    dataTestId={"where-column-like-"+index}
                                                    onChange={(value) => {
                                                        const whereColumn = value;
                                                        script.whereColumns[index].like = whereColumn;
                                                        setScript({...script, whereColumns: [...script.whereColumns]});
                                                    }}
                                                    options={[
                                                        { value: "", label: "Likeタイプを選んでください" },
                                                        { value: "LIKE_PART", label: "BOTH" },
                                                        { value: "LIKE_PREFIX", label: "FRONT" },
                                                        { value: "LIKE_SUFFIX", label: "BACK" }
                                                    ]}
                                                />
                                            </Grid>
                                            <Grid size={1.5}>
                                                <Checkbox data-testid={"where-column-optional-"+index} checked={whereColumn.optional} onChange={(e)=>{
                                                    script.whereColumns[index].optional = (e.target as HTMLInputElement).checked;
                                                    setScript({...script, whereColumns: [...script.whereColumns]});
                                                }}/>
                                            </Grid>
                                            <Grid size={1}>
                                                <Button onClick={()=>{deleteWhereColumn(index)}} data-testid={"where-column-delete-button-"+index}>削除</Button>
                                            </Grid>
                                        </Grid>
                                    ))
                                }
                                <Box textAlign="left" marginTop={2} marginBottom={2}><Button variant="outlined" onClick={addWhereColumn}>新しいWhereカラムを追加する  </Button></Box>
                            </Box>
                        </TabPanel>
                    </TabContext>
                </Box>
            </Box>
        </Dialog>
    );
}

export default CodeInputDialog;