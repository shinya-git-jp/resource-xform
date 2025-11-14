import { create } from 'zustand'

export const useSettingStore = create<SettingStore>((set) => ({
  globalSetting: null,
  settings: [],
  setting: {
    id: "",
    savedName: "",
    transform: {
      encoding: "UTF-8",
      forceAliasColumn: false,
      entityQuery: true,
      useForeignKey: false,
      useExpMap: false
    },
    savedTime: new Date().toISOString()
  },
  setGlobalSetting: (globalSetting: Setting) => set(() => ({ globalSetting: globalSetting })),
  removeSetting: (id: string) => set((state) => ({ settings: state.settings.filter((setting) => setting.id !== id) })),
  editSetting: (id: string, newSetting: Setting) => set((state) => ({ settings: state.settings.map((setting) => (setting.id === id ? { ...setting, ...newSetting } : setting)) })),
  addSetting: (newSetting: Setting) => set((state) => ({ settings: [newSetting, ...state.settings] })),
  setSettings: (settings: Array<Setting>) => set(() => ({ settings: settings })),
  setSetting: (setting: Setting) => set(() => ({ setting: setting })),
  setId: (id: string) => set((state) => ({setting: {...state.setting, id: id}})),
  setSavedName: (savedName: string) => set((state) => ({setting: {...state.setting, savedName: savedName}})),
  setTransformEncoding: (encoding: string) => set((state) => ({ setting: { ...state.setting, transform: { ...state.setting.transform, encoding: encoding }} })),
  setForceAliasColumn: (forceAliasColumn: boolean) => set((state) => ({ setting: { ...state.setting, transform: {...state.setting.transform, forceAliasColumn: forceAliasColumn  }}})),
  setQueryMode: (entityQuery: boolean) => set((state) => ({ setting: { ...state.setting, transform: {...state.setting.transform,  entityQuery: entityQuery }}})),
  setUseForeignKey: (useForeignKey: boolean) => set((state) => ({ setting: { ...state.setting, transform: {...state.setting.transform,  useForeignKey: useForeignKey }}})),
  setUseExpMap: (useExpMap: boolean) => set((state) => ({ setting: { ...state.setting, transform: {...state.setting.transform,  useExpMap: useExpMap }}})),
  resetSetting: () => set(() => ({ setting: {
    id: "",
    savedName: "",
    transform: {
      encoding: "UTF-8",
      forceAliasColumn: false,
      entityQuery: true,
      useForeignKey: false,
      useExpMap: false
    },
    savedTime: new Date().toISOString()
  }})),
  resetSettings: () => set(() => ({ settings: []}))
}))