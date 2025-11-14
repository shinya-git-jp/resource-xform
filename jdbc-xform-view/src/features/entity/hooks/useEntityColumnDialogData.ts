import React, { useEffect } from "react";

export const useEntityColumnDialogData = (initialData: EntityColumn) => {
    const [id, setId] = React.useState<number>(initialData.id);
    const [columnName, setColumnName] = React.useState<string>(initialData.columnName);
    const [phyName, setPhyName] = React.useState<string>(initialData.phyName);
    const [dataType, setDataType] = React.useState<string>(initialData.dataType);
    const [size, setSize] = React.useState<string>(initialData.size);
    const [scale, setScale] = React.useState<string>(initialData.scale);
    const [exclusiveKey, setExclusiveKey] = React.useState<boolean>(initialData.exclusiveKey);
    const [generateType, setGenerateType] = React.useState<string>(initialData.generateType);
    const [isPrimaryKey, setIsPrimaryKey] = React.useState<boolean>(initialData.isPrimaryKey);
   
    useEffect(() => {
        setId(initialData.id);
        setColumnName(initialData.columnName);
        setPhyName(initialData.phyName);
        setDataType(initialData.dataType);
        setSize(initialData.size);
        setScale(initialData.scale);
        setExclusiveKey(initialData.exclusiveKey);
        setGenerateType(initialData.generateType);
        setIsPrimaryKey(initialData.isPrimaryKey);
    }, [initialData]);
    return {
        id, setId, columnName, setColumnName, phyName, setPhyName,
        dataType, setDataType, size, setSize, scale, setScale, exclusiveKey, setExclusiveKey,
        generateType, setGenerateType, isPrimaryKey, setIsPrimaryKey
    }
}