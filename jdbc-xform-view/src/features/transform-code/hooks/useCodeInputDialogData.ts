import React from "react";
import { useEntityStore } from "../../../store/entity-store";
import { useInputStore } from "../../../store/input-code-store";
import { useSettingStore } from "../../../store/setting-store";

export const useCodeInputDialogData = (initialData: Script) => {
    const scripts = useInputStore((state) => state.scripts);
    const [script, setScript] = React.useState(initialData);
    const entities = useEntityStore((state) => state.entities);
    const settings = useSettingStore((state) => state.settings);
    
    React.useEffect(() => {
        setScript(initialData);
    }, [initialData]);
    return {
        scripts,
        script,
        setScript,
        entities,
        settings,
    }
}