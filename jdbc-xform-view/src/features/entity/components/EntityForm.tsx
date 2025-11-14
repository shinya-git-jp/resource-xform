import { Box, Button, InputLabel, MenuItem, Select, TextField, Tooltip, Typography } from "@mui/material";
import EntityColumnDialog from "./EntityColumnDialog";
import { EntitySchemaInput, readYaml } from "../../../utils/utils";
import { DataGrid, GridColDef } from "@mui/x-data-grid";
import Grid from '@mui/material/Grid2';
import { useEntityDialogData } from "../hooks/useEntityDialogData";
import CustomTextField from "../../../components/CustomTextField";
import CustomLabel from "../../../components/CustomLabel";
import InfoIcon from '@mui/icons-material/Info';
import Tab from '@mui/material/Tab';
import TabContext from '@mui/lab/TabContext';
import TabList from '@mui/lab/TabList';
import TabPanel from '@mui/lab/TabPanel';
import React from "react";
import { boolean, object, string, number } from 'zod';

interface EntityDialogProps {
    initialEntity: Entity;
    onSubmit: (entity: Entity) => void;
    isForm?: boolean;
    onClose: () => void;
}

const EntityForm: React.FC<EntityDialogProps> = ({
    initialEntity,
    onSubmit,
    isForm = true,
    onClose
})=> {
    const columns: GridColDef[] = [
        { field: 'id', headerName: "ID", width: 40 },
        { field: 'columnName', headerName: 'カラム名', width: 130 },
        { field: 'phyName', headerName: '物理名', width: 130 },
        { field: 'dataType', headerName: 'データタイプ', width: 130 },
        { field: 'size', headerName: 'サイズ', width: 70 },
        { field: 'scale', headerName: 'スケール', width: 70 },
        { field: 'exclusiveKey', headerName: '排他フラグ', width: 70 },
        { field: 'generateType', headerName: 'ジェネレートタイプ', width: 130 },
        { field: 'isPrimaryKey', headerName: 'プライマリキー', width: 130 },
        {
            field: 'actions',
            headerName: 'アクション',
            width: 150,
            renderCell: (params) => (
            <div>
                <Button
                onClick={() => {handleEditColumn(params.row.id)}}
                variant="outlined"
                color="primary"
                size="small"
                >
                編集
                </Button>
                <Button
                onClick={() => {removeColumn(params.row.id)}}
                variant="outlined"
                color="error"
                size="small"
                style={{ marginLeft: '8px' }}
                >
                削除
                </Button>
            </div>
            ),
        },
    ];
    const {entity, setEntity, editColumn, fileInputRef, setEditColumn, openColumnDialog, setOpenColumnDialog} = useEntityDialogData(initialEntity);
    const [tabIndex, setTabIndex] = React.useState('1');
    const handleChange = (event: React.SyntheticEvent, newValue: string) => {
    setTabIndex(newValue);
    };
    const removeColumn = (id: number) => {
        const entitiesTemp = [...entity.columns];
        entitiesTemp.splice(id, 1);
        setEntity({...entity, columns: [...entitiesTemp]});
    };
    const handleEditColumn = (id: number) => {
        const column = entity.columns.find((column: EntityColumn) => column.id === id);
        if (column) {
            setEditColumn({
                id: id,
                columnName: column.columnName,
                phyName: column.phyName,
                dataType: column.dataType,
                size: column.size,
                scale: column.scale,
                exclusiveKey: column.exclusiveKey,
                generateType: column.generateType,
                isPrimaryKey: column.isPrimaryKey
            });
        }
        setOpenColumnDialog(true);
    }
    const handleClickOpenEntityDialog = () => {
        setEditColumn({
            id: entity.columns.length,
            columnName: "",
            phyName: "",
            dataType: "VARCHAR",
            size: "0",
            scale: "0",
            exclusiveKey: false,
            generateType: "-",
            isPrimaryKey: false
        });
        setOpenColumnDialog(true);
    }
    const handleCloseEntityDialog = () => {  
        setOpenColumnDialog(false);
        resetColumnFields();
    }
    const paginationModel = { page: 0, pageSize: 5 };
    const addColumn = (newColumn: EntityColumn) => {
        const entitiesTemp = [...entity.columns];
        const newEntity = {
            id: newColumn.id,
            columnName: newColumn.columnName,
            phyName: newColumn.phyName,
            dataType: newColumn.dataType,
            size: newColumn.size,
            scale: newColumn.scale,
            exclusiveKey: newColumn.exclusiveKey,
            generateType: newColumn.generateType,
            isPrimaryKey: newColumn.isPrimaryKey,
            entity: entity
        };
        entitiesTemp.push(newEntity);
        setEntity({...entity, columns: [...entitiesTemp]});
    }
    const updateColumn = (newColumn: EntityColumn)=> {
        const entitiesTemp = [...entity.columns];
        const column = entitiesTemp.find((column) => column.id === newColumn.id);
        column["columnName"] = newColumn.columnName;
        column["phyName"] = newColumn.phyName;
        column["dataType"] = newColumn.dataType;
        column["size"] = newColumn.size;
        column["scale"] = newColumn.scale;
        column["exclusiveKey"] = newColumn.exclusiveKey;
        column["generateType"] = newColumn.generateType;
        column["isPrimaryKey"] = newColumn.isPrimaryKey;
        setEntity({...entity, columns: [...entitiesTemp]});
    }
    const addOrUpdateColumn = (column: EntityColumn) => {
        const entitiesTemp = [...entity.columns];
        const e = entitiesTemp.find(entity=> entity.id == column.id);
        if (e) {
            updateColumn(column);
        } else {
            addColumn(column);
        }
        handleCloseEntityDialog();
        resetColumnFields();
    }
    const resetColumnFields = ()=> {
        setEditColumn(
            {
                id: 0,
                columnName: "",
                phyName: "",
                dataType: "",
                size: "0",
                scale: "0",
                exclusiveKey: false,
                generateType: "",
                isPrimaryKey: false
            }
        )
        setOpenColumnDialog(false);
    }
    const addUniqueKey = () => {
        entity.uniqueKeys.push({
            name: "",
            columns: []
        });
        setEntity({...entity, uniqueKeys: [...entity.uniqueKeys]});
    }
    const removeUniqueKey = (id: number) => {
        entity.uniqueKeys.splice(id, 1);
        setEntity({...entity, uniqueKeys: [...entity.uniqueKeys]});
    }
    const addForeignKey = () => {
        entity.foreignKeys.push({
            name: "",
            entity: "",
            columns: []
        });
        setEntity({...entity, foreignKeys: [...entity.foreignKeys]});
    }
    const removeForeignKey = (id: number) => {
        entity.foreignKeys.splice(id, 1);
        setEntity({...entity, foreignKeys: [...entity.foreignKeys]});
    }
    const addUniqueKeyColumn = (uniqueKeyId: number) => {
        entity.uniqueKeys[uniqueKeyId].columns.push({
            name: -1
        });
        setEntity({...entity});
    }
    const addForeignKeyColumn = (foreignKeyId: number) => {
        entity.foreignKeys[foreignKeyId].columns.push({
            srcColumn: "",
            refColumn: "",
            fixedValue: ""
        });
        setEntity({...entity});
    }
    const removeUniqueKeyColumn = (uniqueKeyId: number, columnId: number) => {
        entity.uniqueKeys[uniqueKeyId].columns.splice(columnId, 1);
        setEntity({...entity, uniqueKeys: [...entity.uniqueKeys]});
    }
    const removeForeignKeyColumn = (foreignKeyId: number, columnId: number) => {
        entity.foreignKeys[foreignKeyId].columns.splice(columnId, 1);
        setEntity({...entity, foreignKeys: [...entity.foreignKeys]});
    }
    const foreignKeyColumnSchema = object({
        srcColumn: string().min(1, "「参照元カラム」は必須項目です。"),
        refColumn: string().nullable().optional(), 
        fixedValue: string().nullable().optional(), 
    }).refine((data) => {
        const isRefColumnsPresent = data.refColumn !== null && data.refColumn !== undefined && data.refColumn !== '';
        const isFixedValuePresent = data.fixedValue !== null && data.fixedValue !== undefined && data.fixedValue !== '';
        if (!isFixedValuePresent && !isRefColumnsPresent) {
            return false;
        }
        return true;
    }, {
        message: "外部キーの場合、「参照元カラム」または「固定値」のいずれか一方のみを指定する必要があります。",
        path: ['refColumns', 'fixedValue'], 
    });
    const validateForm = async (entity: Entity) => {
        let entitySchema = object({
            id: string().min(1, "「ID」は必須項目です。"),
            savedName: string().min(1, "「保存名」は必須項目です。"),
            name: string().min(1, "「エンティティ名」は必須項目です。"),
            phyName: string().min(1, "「物理名」は必須項目です。"),
            databaseName: string().min(1, "「データベース名」は必須項目です。"),
            columns: object({
                id: number(),
                columnName: string().min(1, "「カラム名」は必須項目です。"),
                phyName: string().min(1, "「物理名」は必須項目です。"),
                dataType: string().min(1, "「データタイプ」は必須項目です。"),
                size: string().min(1, "「サイズ」は必須項目です。"),
                scale: string().min(1, "「スケール」は必須項目です。"),
                exclusiveKey: boolean(),
                generateType: string().min(1, "「ジェネレートタイプ」は必須項目です。"),
                isPrimaryKey: boolean()
            }).array().min(1, "少なくとも1つのカラムが必要です。"),
            uniqueKeys: object({
                name: string().min(1, "「ユニークキー名」は必須項目です。"),
                columns: object({
                    name: number().gt(-1, "「ユニークキーカラム」は必須項目です。"),
                }).array().min(1, "少なくとも1つのユニークキーカラムが必要です。")
            }).array().min(0),
            foreignKeys: object({
                name: string().min(1, "「外部キー名」は必須項目です。"),
                entity: string().min(1, "「参照エンティティ」は必須項目です。"),
                columns: foreignKeyColumnSchema.array().min(1, "少なくとも1つの外部キー詳細が必要です。")
            }).array().min(0),
            savedTime: string().default(new Date().toLocaleString())
        })

        return await entitySchema.safeParse(entity);
    }
    const requiredRefs = {
        id: React.useRef<HTMLInputElement>(null),
        savedName: React.useRef<HTMLInputElement>(null),
        name: React.useRef<HTMLInputElement>(null),
        phyName: React.useRef<HTMLInputElement>(null),
        databaseName: React.useRef<HTMLInputElement>(null),
        columns: React.useRef<HTMLInputElement>(null),
        uniqueKeys: {
            name: React.useRef<HTMLInputElement>(null),
        }   
    };
    const [errorField, setErrorField] = React.useState<string>("");
    return (
        <div>
            <EntityColumnDialog
                initialEntityColumn={editColumn}
                open={openColumnDialog}
                onClose={handleCloseEntityDialog}
                onSubmit={addOrUpdateColumn}
            />
             <Box textAlign="center" component={"form"} onSubmit={async (e) => {
                e.preventDefault();
                const name = prompt("変換設定の保存名を入力してください:", entity.savedName);
                if (name === null) {
                    return;
                }
                const validatedResult = await validateForm({...entity, savedName: name});
                if (!validatedResult.success) {
                    const errorPath = validatedResult.error.errors[0].path;
                    setErrorField(errorPath.join('.'));
                    let ref = requiredRefs;
                    let tabToSet = tabIndex;
                    if (errorPath[0] === "columns") tabToSet = "2";
                    else if (errorPath[0] === "uniqueKeys") tabToSet = "3";
                    else if (errorPath[0] === "foreignKeys") tabToSet = "4";
                    else tabToSet = "1";

                    for (const key of errorPath) {
                        if (ref[key]) ref = ref[key];
                    }
                    console.log(validatedResult)
                    alert(validatedResult.error.errors[0].message);
                    
                    if (tabToSet !== tabIndex) {
                        setTabIndex(tabToSet);
                        setTimeout(() => {
                        if (ref && 'current' in ref && ref.current) {
                            (ref.current as HTMLInputElement).focus();
                        }
                        }, 100); 
                    } else {
                        if (ref && 'current' in ref && ref.current) {
                        (ref.current as HTMLInputElement).focus();
                        }
                    }
                    
                    return;
                } else {
                    setErrorField("");
                } 
                const validatedEntity = validatedResult.data;
                if (name !== null) {
                    onSubmit({
                        id: validatedEntity.id,
                        savedName: validatedEntity.savedName,
                        name: validatedEntity.name,
                        phyName: validatedEntity.phyName,
                        databaseName: validatedEntity.databaseName,
                        columns: entity.columns,
                        uniqueKeys: entity.uniqueKeys,
                        foreignKeys: entity.foreignKeys,
                        savedTime: new Date().toISOString()
                    });
                }
                onClose();
            }}>
            <Box sx={{padding: 5}}>
                {
                    isForm ?
                        <Box  display="flex" flexDirection="row-reverse" gap="5px" textAlign={"right"} marginBottom={"10px"}>
                            <Button variant="outlined" type="submit">保存</Button>
                        </Box> :
                        <></>
                }
                <TabContext value={tabIndex}>
                    <Box sx={{ borderBottom: 1, borderColor: 'divider' }}>
                    <TabList onChange={handleChange} aria-label="lab API tabs example">
                        <Tab label="エンティティ情報" value="1" />
                        <Tab label="カラム" value="2" />
                        <Tab label="ユニークキー" value="3" />
                        <Tab label="外部キー" value="4" />
                    </TabList>
                    </Box>
                    <TabPanel value="1">
                        <Typography textAlign={"left"} fontSize={14} sx={{color: "#999797"}}marginBottom={2}>
                            このタブは変換されたアウトプットのフォーマットに関係する項目です。
                        </Typography>
                        <Box textAlign="center" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 3}}>
                            <Box textAlign="start">
                                <CustomTextField
                                    label="エンティティ名:"
                                    useTooltip={true}
                                    tooltipText="エンティティが属するデータベースの名前。"
                                    value={entity.name}
                                    error={errorField === 'name'}
                                    placeholder='エンティティ名'
                                    onChange={(value) => setEntity({... entity, name: value})}
                                    ariaLabel="entityName"
                                />
                            </Box>
                            <Box marginTop="10px" textAlign="start">
                                <CustomTextField
                                    label="物理名:"
                                    useTooltip={true}
                                    error={errorField === 'phyName'}
                                    tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                    value={entity.phyName}
                                    placeholder='物理名'
                                    onChange={(value) => setEntity({... entity, phyName: value})}
                                    ariaLabel="phyName"
                                />
                            </Box>
                            <Box marginTop="10px" textAlign="start">
                                <CustomTextField
                                    label="データベース名:"
                                    useTooltip={true}
                                    error={errorField === 'databaseName'}
                                    tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                    value={entity.databaseName}
                                    placeholder='データベース名'
                                    onChange={(value) => setEntity({... entity, databaseName: value})}
                                    ariaLabel="databaseName"
                                />
                            </Box>
                        </Box>
                    </TabPanel>
                    <TabPanel value="2">
                        <Typography textAlign={"left"} fontSize={14} sx={{color: "#999797"}}marginBottom={2}>
                            このタブは変換されたアウトプットのフォーマットに関係する項目です。
                        </Typography>
                        <Box textAlign="center" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 3}}>
                            <Typography fontWeight={"bold"} textAlign={"left"} marginBottom={1}>カラム</Typography>
                            
                            <DataGrid
                                rows={entity.columns}
                                columns={columns}
                                initialState={{ pagination: { paginationModel } }}
                                pageSizeOptions={[5, 10]}
                                sx={{ border: 0 }}
                            />
                            <Box textAlign="left" marginBottom={2}><Button variant="outlined" onClick={handleClickOpenEntityDialog}>新しいカラムを追加する  </Button></Box>
                        </Box>
                    </TabPanel>
                    <TabPanel value="3">
                        <Box textAlign="left" marginTop={2} marginBottom={2}><Button variant="outlined" onClick={addUniqueKey}>新しいユニークキーを追加する  </Button></Box>
                         {
                                entity.uniqueKeys.map((uniqueKey, index) => (
                                    (
                                    <Box textAlign="center" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 2}}>
                                        <Typography fontWeight={"bold"} textAlign={"left"} marginBottom={1}>
                                            ユニークキー - {index + 1}
                                            <Button onClick={()=>{removeUniqueKey(index)}} data-testid={"delete-unique-key-" + (index + 1)}>削除</Button>
                                        </Typography>
                                        <Box paddingTop={3} paddingBottom={1} textAlign="start">
                                            <CustomTextField
                                                label="ユニークキー名:"
                                                useTooltip={true}
                                                error={errorField === 'uniqueKeys.' + index + '.name'}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                                value={uniqueKey.name}
                                                placeholder='ユニークキー名'
                                                onChange={(value) => setEntity({...entity, uniqueKeys: [...entity.uniqueKeys.slice(0, index), {...uniqueKey, name: value}, ...entity.uniqueKeys.slice(index + 1)]})}
                                                ariaLabel="uniqueKeyName"/>
                                        </Box>
                                        <Box marginTop="10px" textAlign="start">
                                            <CustomLabel
                                                label="ユニークキーカラム:"
                                                useTooltip={true}
                                                tooltipText="ユニークキーに含まれるカラムを設定します。"
                                            />
                                            {
                                                uniqueKey.columns.map((column, columnIndex) => (
                                                (
                                                    <Grid container spacing={2} marginTop={1}>
                                                        <Grid size={4}>
                                                            <Select
                                                            required
                                                            size="small"
                                                            value={column.name}
                                                            error={errorField === 'uniqueKeys.' + index + '.columns.' + columnIndex + '.name'}
                                                            fullWidth={true}
                                                            data-testid={"unique-key-column-select-" + (index + 1) + "-" + (columnIndex + 1)}
                                                            onChange={(e) => {setEntity({...entity, uniqueKeys: [...entity.uniqueKeys.slice(0, index), {...uniqueKey, columns: [...uniqueKey.columns.slice(0, columnIndex), {...column, name: e.target.value}, ...uniqueKey.columns.slice(columnIndex + 1)]}, ...entity.uniqueKeys.slice(index + 1)]})}}
                                                            >
                                                                {entity.columns.map((column, index2)=> ((
                                                                    <MenuItem value={column.id} data-testid={"unique-key-column-select-item-"+ (index2 + 1)}>{column.columnName}</MenuItem>
                                                                )))}
                                                            
                                                            </Select>
                                                        </Grid>
                                                        <Grid size={8}><Button onClick={()=> {removeUniqueKeyColumn(index, columnIndex)}} data-testid={"delete-unique-key-column-" + (index + 1) + "-" + (columnIndex + 1)}>削除</Button></Grid>
                                                    </Grid>
                                                )))
                                            }
                                            <Box textAlign="left" marginTop={2} marginBottom={2}>
                                                <Button variant="outlined" onClick={()=>addUniqueKeyColumn(index)} data-testid={"add-unique-key-column-" + (index + 1)}>新しいユニークキーカラムを追加する  </Button>
                                            </Box>

                                            
                                        </Box>
                                        
                                        
                                    </Box>
                                    )
                                ))
                            }
                            
                    </TabPanel>
                    <TabPanel value="4">
                        <Box textAlign="left" marginTop={2} marginBottom={2}><Button variant="outlined" onClick={addForeignKey}>新しい外部キーを追加する  </Button></Box>
                        {
                                entity.foreignKeys.map((foreignKey, index) => (
                                <> 
                                    <Box textAlign="center" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 2}}>
                                        <Typography fontWeight={"bold"} textAlign={"left"} marginBottom={1}>
                                            外部キー - {index + 1}
                                            <Button onClick={()=>removeForeignKey(index)} data-testid={"delete-foreign-key-"+(index + 1)}>削除</Button>
                                        </Typography>
                                        <Box paddingTop={3} paddingBottom={1} textAlign="start">
                                            <CustomTextField
                                                label="外部キー名:"
                                                useTooltip={true}
                                                error={errorField === 'foreignKeys.' + index + '.name'}
                                                tooltipText="インプットファイルを読み込むためのエンコーディング。"
                                                value={foreignKey.name}
                                                placeholder='外部キー名'
                                                onChange={(value) => setEntity({...entity, foreignKeys: [...entity.foreignKeys.slice(0, index), {...foreignKey, name: value}, ...entity.foreignKeys.slice(index + 1)]})}
                                                ariaLabel="foreignKeyName"/>
                                        </Box>
                                        <Box marginTop="10px" textAlign="start">
                                            <CustomTextField
                                                label="参照エンティティ:"
                                                useTooltip={true}
                                                error={errorField === 'foreignKeys.' + index + '.entity'}
                                                tooltipText="外部キーが参照するエンティティの名前を設定します。"
                                                value={foreignKey.entity}
                                                placeholder='参照エンティティ'
                                                onChange={(value) => setEntity({...entity, foreignKeys: [...entity.foreignKeys.slice(0, index), {...foreignKey, entity: value}, ...entity.foreignKeys.slice(index + 1)]})}
                                                ariaLabel="foreignKeyEntity"/>
                                        </Box>
                                        <Typography fontWeight={"bold"} textAlign={"left"} marginTop={2}>外部キー詳細</Typography>
                                        {
                                            foreignKey.columns.map((column, columnIndex) => (
                                                (<>
                                                    <Grid container spacing={2}>
                                                        <Grid size={3}>
                                                            <Box paddingTop={1} paddingBottom={1} textAlign="start">
                                                                <div style={{display: "flex", textAlign: "center"}}>
                                                                    <InputLabel required>元カラム: </InputLabel>
                                                                    <Tooltip title="インプットファイルを読み込むためのエンコーディング。" arrow>
                                                                        <InfoIcon fontSize='small'></InfoIcon>
                                                                    </Tooltip>
                                                                </div>
                                                                <Select
                                                                required
                                                                error={errorField === 'foreignKeys.' + index + '.columns.' + columnIndex + '.srcColumn'}
                                                                data-testid={"foreign-key-column-select-" + (index + 1) + "-" + (columnIndex + 1)}
                                                                size="small"
                                                                value={column.srcColumn}
                                                                fullWidth={true}
                                                                onChange={(e) => {setEntity({...entity, foreignKeys: [...entity.foreignKeys.slice(0, index), {...foreignKey, columns: [...foreignKey.columns.slice(0, columnIndex), {...column, srcColumn: e.target.value}, ...foreignKey.columns.slice(columnIndex + 1)]}, ...entity.foreignKeys.slice(index + 1)]})}}
                                                                >
                                                                    {entity.columns.map((column, index2)=> ((
                                                                        <MenuItem value={column.columnName} data-testid={"foreign-key-column-select-item-" + (index2 + 1)}>{column.columnName}</MenuItem>
                                                                    )))}
                                                                
                                                                </Select>
                                                            </Box>
                                                        </Grid>
                                                        <Grid size={3}>
                                                            <Box paddingTop={1} paddingBottom={1} textAlign="start">
                                                                <CustomTextField
                                                                    label="参照カラム:"
                                                                    useTooltip={true}
                                                                    error={errorField === 'foreignKeys.' + index + '.columns.' + columnIndex + '.refColumn'}
                                                                    tooltipText="外部キーが参照するカラムの名前を設定します。"
                                                                    data-testid={"foreign-key-ref-column-select-" + (index + 1) + "-" + (columnIndex + 1)}
                                                                    placeholder='参照カラム'
                                                                    onChange={(value) => setEntity({...entity, foreignKeys: [...entity.foreignKeys.slice(0, index), {...foreignKey, columns: [...foreignKey.columns.slice(0, columnIndex), {...column, refColumn: value}, ...foreignKey.columns.slice(columnIndex + 1)]}, ...entity.foreignKeys.slice(index + 1)]})}
                                                                    value={column.refColumn}
                                                                    isRequired={false}
                                                                    ariaLabel={"foreign-key-ref-column-select-" + (index + 1) + "-" + (columnIndex + 1)}
                                                                />
                                                            </Box>
                                                        </Grid>
                                                        <Grid size={3}>
                                                            <Box paddingTop={1} paddingBottom={1} textAlign="start">
                                                                <CustomTextField
                                                                    label="固定値:"
                                                                    useTooltip={true}
                                                                    error={errorField === 'foreignKeys.' + index + '.columns.' + columnIndex + '.fixedValue'}
                                                                    tooltipText="外部キーの固定値を設定します。"
                                                                    ariaLabel={"foreign-key-fixed-value-" + (index + 1) + "-" + (columnIndex + 1)}
                                                                    data-testid={"foreign-key-fixed-value-" + (index + 1) + "-" + (columnIndex + 1)}
                                                                    placeholder='固定値'
                                                                    isRequired={false}
                                                                    onChange={(value) => setEntity({...entity, foreignKeys: [...entity.foreignKeys.slice(0, index), {...foreignKey, columns: [...foreignKey.columns.slice(0, columnIndex), {...column, fixedValue: value}, ...foreignKey.columns.slice(columnIndex + 1)]}, ...entity.foreignKeys.slice(index + 1)]})}
                                                                    value={column.fixedValue}
                                                                />
                                                            </Box>
                                                        </Grid>
                                                        <Grid size={3} display="flex" alignItems="center" justifyContent="start" paddingTop={2.5}>
                                                            <Button onClick={()=>removeForeignKeyColumn(index, columnIndex)} data-testid={"delete-foreign-key-column-" + (index + 1) + "-" + (columnIndex + 1)}>削除</Button>
                                                        </Grid>
                                                    </Grid>
                                                </>)
                                            ))
                                        }
                                        <Box textAlign="left" marginTop={2} marginBottom={2}><Button variant="outlined" onClick={()=>addForeignKeyColumn(index)} data-testid={"add-foreign-key-column-" + (index + 1)}>新しい詳細を追加する  </Button></Box>
                                    </Box>
                                </>   
                                ))
                            }
                            
                    </TabPanel>
                </TabContext>
                        <div id="loadingOverlay3" className="overlay">
                            <div style={{display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', height: '100%'}}>
                                <div className="spinner"></div>
                                <div style={{ paddingLeft: '20px', paddingTop: '20px' }}>確認中...</div>
                            </div>
                        </div>
                </Box>
            </Box>
        </div>
    );
}
export default EntityForm;