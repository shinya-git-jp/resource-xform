type SettingStore = {
  globalSetting: Setting | null;
  settings: Array<Setting>;
  setting: Setting;
  setGlobalSetting: (globalSetting: Setting) => void;
  removeSetting: (id: string) => void;
  editSetting: (id: string, newSetting: Setting) => void;
  addSetting: (newSetting: Setting) => void;
  setSettings: (settings: Array<Setting>) => void;
  setSetting: (setting: Setting) => void;
  setId: (id: string) => void;
  setSavedName: (savedName: string) => void;
  setTransformEncoding: (encoding: string) => void;
  setForceAliasColumn: (forceAliasColumn: boolean) => void;
  setQueryMode: (queryMode: QueryMode) => void;
  setUseForeignKey: (useForeignKey: boolean) => void;
  setUseExpMap: (useExpMap: boolean) => void;
  resetSetting: () => void;
  resetSettings: () => void;
};

type Setting = {
  id: string;
  savedName: string;
  transform: {
    encoding: string;
    forceAliasColumn: boolean;
    entityQuery: QueryMode;
    useForeignKey: boolean;
    useExpMap: boolean;
  };
  savedTime: string;
}