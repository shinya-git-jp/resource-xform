import React from "react";
import { useEntityStore } from "../../../store/entity-store";
import { saveEntitiesToBrowser } from "../../../utils/utils";

export const useEntityListPageData = () => {
    const [openDialog, setOpenDialog] = React.useState(false);
    const addEntity = useEntityStore((state) => state.addEntity);
    const entities = useEntityStore((state: {entities})  => state.entities);
    const setEntities = useEntityStore((state: {setEntities})  => state.setEntities);
    const [entity, setEntity] = React.useState<Entity>({
        id: "",
        savedName: "",
        name: "",
        phyName: "",
        databaseName: "",
        columns: [],
        uniqueKeys: [],
        foreignKeys: [],
        savedTime: new Date().toISOString()
    })
    const [entitiesChecked, setEntitiesChecked] = React.useState({});
    const removeEntity = useEntityStore((state: {removeEntity})=> state.removeEntity);
    const fileInputRef = React.useRef(null);
    const [searchTerm, setSearchTerm] = React.useState(""); 
    const resetEntity = useEntityStore((state)  => state.resetEntity);

    React.useEffect(()=> {
        saveEntitiesToBrowser(entities);
    }, [entities])
    return {
        openDialog,
        addEntity,
        setOpenDialog,
        entities,
        setEntities,
        setEntity,
        entitiesChecked,
        setEntitiesChecked,
        removeEntity,
        fileInputRef,
        searchTerm,
        setSearchTerm,
        entity,
        resetEntity
    }
}