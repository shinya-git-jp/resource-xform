import React from "react";
import { useEntityStore } from "../../../store/entity-store";
import { saveEntitiesToBrowser } from "../../../utils/utils";

export const useEntityDialogData = (initialData: Entity) => {
    const entities = useEntityStore((state) => state.entities);
    const [entity, setEntity] = React.useState<Entity>(initialData);
    const fileInputRef = React.useRef(null);
    const [openColumnDialog, setOpenColumnDialog] = React.useState(false);
    const [editColumn, setEditColumn] = React.useState<EntityColumn>({
        id: 0,
        columnName: "test",
        phyName: "",
        dataType: "VARCHAR",
        size: "",
        scale: "",
        exclusiveKey: false,
        generateType: "",
        isPrimaryKey: false
    });
    
    React.useEffect(() => {
        saveEntitiesToBrowser(entities);
    }, [entities]);
    React.useEffect(() => {
        setEntity(initialData);
    }
    , [initialData]);
    

    return {entities, fileInputRef, entity, setEntity, editColumn, setEditColumn, openColumnDialog, setOpenColumnDialog}
};