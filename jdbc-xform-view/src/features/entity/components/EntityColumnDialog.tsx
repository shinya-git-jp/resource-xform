import { Box, Button, Dialog, DialogActions, DialogContent, DialogTitle } from "@mui/material"
import { useEntityColumnDialogData } from "../hooks/useEntityColumnDialogData";
import CustomSelect from "../../../components/CustomSelect";
import CustomTextField from "../../../components/CustomTextField";
import CustomCheckbox from "../../../components/CustomCheckbox/CustomCheckbox";

interface EntityColumnDialogProps {
    open: boolean;
    initialEntityColumn: EntityColumn;
    onClose: () => void;
    onSubmit: (entityColumn: EntityColumn) => void;
}

export const EntityColumnDialog: React.FC<EntityColumnDialogProps> = ({open, initialEntityColumn, onClose, onSubmit}) => {
    const {id, columnName, setColumnName, phyName, setPhyName,
        dataType, setDataType, size, setSize, scale, setScale, exclusiveKey, setExclusiveKey,
        generateType, setGenerateType, isPrimaryKey, setIsPrimaryKey} = useEntityColumnDialogData(initialEntityColumn);
    return (
        <Dialog 
            open={open} 
            onClose={onClose} component={"form"} maxWidth="md" onSubmit={(e)=> {
            e.preventDefault();
            onSubmit({
                id: id,
                columnName: columnName,
                phyName: phyName,
                dataType: dataType,
                size: size,
                scale: scale,
                exclusiveKey: exclusiveKey,
                generateType: generateType,
                isPrimaryKey: isPrimaryKey
            });
        }}>
            <DialogTitle>エンティティカラム詳細</DialogTitle>
            <DialogContent>
                <Box textAlign="start" marginTop={0.5}>
                    <CustomTextField
                        label="カラム名:"
                        useTooltip={true}
                        tooltipText="インプットファイルを読み込むためのエンコーディング。"
                        placeholder="カラム名"
                        value={columnName}
                        onChange={setColumnName}
                        ariaLabel="columnName"
                    />
                </Box>
                
                <Box textAlign="start" marginTop={0.5}>
                    <CustomTextField
                        label="物理名:"
                        useTooltip={true}
                        tooltipText="インプットファイルを読み込むためのエンコーディング。"
                        placeholder="物理名"
                        value={phyName}
                        onChange={setPhyName}
                        ariaLabel="phyName"
                    />
                </Box>
                <Box textAlign="start" marginTop={0.5}>
                    <CustomSelect
                        label="データタイプ:"
                        useTooltip={true}
                        tooltipText="インプットファイルを読み込むためのエンコーディング。"
                        value={dataType}
                        onChange={setDataType}
                        ariaLabel="dataType"
                        options={[
                            { value: "VARCHAR", label: "VARCHAR" },
                            { value: "CHAR", label: "CHAR" },
                            { value: "LONGVARCHAR", label: "LONGVARCHAR" },
                            { value: "BOOLEAN", label: "BOOLEAN" },
                            { value: "NUMERIC", label: "NUMERIC" },
                            { value: "BYTE", label: "BYTE" },
                            { value: "SHORT", label: "SHORT" },
                            { value: "INTEGER", label: "INTEGER" },
                            { value: "LONG", label: "LONG" },
                            { value: "FLOAT", label: "FLOAT" },
                            { value: "DOUBLE", label: "DOUBLE" },
                            { value: "DATE", label: "DATE" },
                            { value: "TIMESTAMP", label: "TIMESTAMP" },
                            { value: "BLOB", label: "BLOB" },
                            { value: "CLOB", label: "CLOB" },
                            { value: "BINARY", label: "BINARY" },
                            { value: "TEXT", label: "TEXT" },
                            { value: "RESULTSET", label: "RESULTSET" }
                        ]}
                        dataTestId="dataTypeSelect"
                    />
                </Box>
                <Box textAlign="start" marginTop={0.5}>
                    <CustomTextField
                        label="サイズ:"
                        useTooltip={true}
                        tooltipText="インプットファイルを読み込むためのエンコーディング。"
                        placeholder="サイズ"
                        value={size}
                        onChange={setSize}
                        ariaLabel="size"
                    />
                </Box>
                <Box textAlign="start" marginTop={0.5}>
                    <CustomTextField
                        label="スケール:"
                        useTooltip={true}
                        tooltipText="インプットファイルを読み込むためのエンコーディング。"
                        placeholder="スケール"
                        value={scale}
                        onChange={setScale}
                        ariaLabel="scale"/>
                </Box>
                
                <Box textAlign="start" marginTop={0.5}>
                    <CustomSelect
                        label="ジェネレートタイプ: "
                        useTooltip={true}
                        tooltipText="インプットファイルを読み込むためのエンコーディング。"
                        value={generateType}
                        onChange={(value) => setGenerateType(value)}
                        ariaLabel="generateType"
                        options={[
                            { value: "-", label: "-" },
                            { value: "RandomID", label: "RANDOM ID" },
                            { value: "RegisteredDate", label: "REGISTERED DATE" },
                            { value: "UpdatedDate", label: "UPDATED DATE" },
                            { value: "ExclusiveKey", label: "EXCLUSIVE KEY" }
                        ]}
                    />
                </Box>
                <Box textAlign="start" marginTop={0.5}>
                    <CustomCheckbox
                        label="プライマリキー"
                        useTooltip={true}
                        tooltipText="CRUDタイプがSELECTの場合、エイリアスは仮想項目名にするかどうかのフラグ。trueの場合、エイリアスは仮想項目名になります、falseの場合はSQLクエリに指定されるエイリアスになります。"
                        checked={isPrimaryKey}
                        onChange={(checked) => setIsPrimaryKey(checked)}
                        ariaLabel="isPrimaryKey"
                    />
                </Box>
                <Box textAlign="start" >
                    <CustomCheckbox
                        label="排他キー"
                        useTooltip={true}
                        tooltipText="排他キーは、データの一意性を保証するために使用されます。"
                        checked={exclusiveKey}
                        onChange={(checked) => setExclusiveKey(checked)}
                        ariaLabel="exclusiveKey"
                    />
                </Box>
            </DialogContent>
            <DialogActions>
                <Button onClick={onClose}>キャンセル</Button>
                <Button type="submit">追加</Button>
            </DialogActions>
        </Dialog>
    );
}
export default EntityColumnDialog;