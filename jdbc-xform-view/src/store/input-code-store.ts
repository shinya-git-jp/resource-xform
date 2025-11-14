import { create } from 'zustand'
import { CrudType } from '../types/enum'

export const useInputStore = create<InputStore>((set) => ({
  scripts: [],
  script: {
    id: "",
    description: "",
    sqlScript: "",
    crudType: CrudType.SELECT,
    setting: null,
    entities: [],
    selectColumns: [],
    whereColumns: []
  },
  setScript: (script) => set((state)=> ({...state, script: script})),
  addScript: (newScript) => set((state) => ({ scripts: [newScript, ...state.scripts] })),
  removeScript: (id) => set((state) => ({ scripts: state.scripts.filter((script) => script.id !== id) })),
  editScript: (id, newScript) => set((state) => ({ scripts: state.scripts.map((script) => (script.id === id ? { ...script, ...newScript } : script)) })),
  resetScripts: () => set(() => ({ scripts: [] })),
  resetScript: ()=> set(() => ({ script : {
        id: "",
        description: "",
        sqlScript: "",
        crudType: CrudType.SELECT,
        setting: null,
        entities: [],
        selectColumns: [],
        whereColumns: []
      }
  }))
}))