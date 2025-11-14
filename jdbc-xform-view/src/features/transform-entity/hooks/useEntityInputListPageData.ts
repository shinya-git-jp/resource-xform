import React from "react";
import { useSettingStore } from "../../../store/setting-store";
import { useEntityInputStore } from "../../../store/input-entity-store";

export const useEntityInputListPageData = () => {
   const setGlobalSetting = useSettingStore((state: {setGlobalSetting: any})  => state.setGlobalSetting);
    const [open, setOpen] = React.useState(false);
    const [script, setScript] = React.useState<EntityInput>({
        id: "",
        description: "",
        entity: null,
        setting: null
    });
    const [openPreview, setOpenPreview] = React.useState(false);
    const settings = useSettingStore((state: {settings: Setting[]})  => state.settings);
    const [tempGlobalSetting, setTempGlobalSetting] = React.useState<Setting>(null);
    const scripts = useEntityInputStore((state: {scripts: EntityInput[]})  => state.scripts);
    const removeScript = useEntityInputStore((state)  => state.removeScript);
    const [scriptsChecked, setScriptsChecked] = React.useState({});
    const addScript = useEntityInputStore((state: {addScript: any}) => state.addScript);
    const [searchTerm, setSearchTerm] = React.useState(""); 
    
    return {
        open,
        setOpen,
        openPreview,
        setOpenPreview,
        settings,
        setGlobalSetting,
        tempGlobalSetting,
        setTempGlobalSetting,
        scripts,
        setScript,
        removeScript,
        scriptsChecked,
        setScriptsChecked,
        script,
        addScript,
        searchTerm,
        setSearchTerm
    };
}