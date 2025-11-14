import { create } from 'zustand'

export const useEntityInputStore = create<EntityInputStore>((set) => ({
  scripts: [],
  script: {
    id: "0",
    description: "",
    entity: {
      id: "",
      savedName: "",
      name: "",
      phyName: "",
      databaseName: "",
      columns: [],
      uniqueKeys: [],
      foreignKeys: [],
      savedTime: new Date().toISOString()
    },
    setting: null
  },
  setScript: (script) => set((state)=> ({...state, script: script})),
  addScript: (newScript) => set((state) => ({ scripts: [newScript, ...state.scripts] })),
  removeScript: (id) => set((state) => ({ scripts: state.scripts.filter((script) => script.id !== id) })),
  editScript: (id, newScript) => set((state) => ({ scripts: state.scripts.map((script) => (script.id === id ? { ...script, ...newScript } : script)) })),
  resetScripts: () => set(() => ({ scripts: [] })),
  resetScript: ()=> set(() => ({ script : {
    id: "0",
    description: "",
    entity: {
      id: "",
      savedName: "",
      name: "",
      phyName: "",
      databaseName: "",
      columns: [],
      uniqueKeys: [],
      foreignKeys: [],
      savedTime: new Date().toISOString()
    },
    setting: null
      }
  }))
}))