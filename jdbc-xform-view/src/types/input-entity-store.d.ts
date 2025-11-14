
type EntityInputStore = {
  scripts: Array<EntityInput>;
  script: EntityInput;
  setScript: (script: EntityInput) => void;
  addScript: (newScript: EntityInput) => void;
  removeScript: (id: string) => void;
  editScript: (id: string, newScript: EntityInput) => void;
  resetScripts: () => void;
  resetScript: () => void;
};

type EntityInput = {
  id: string;
  description: string;
  entity: Entity;
  setting: Setting;
};

type TransformOutput = {
  description: string;
  sqlScript: string;
  type: string;
  apiCodes: Map<string, string>;
  input: Script;
  id: string;
}

type ScriptRequest = {
  description: string;
  script: string;
  crudType: CrudType;
  entities: Array<Entity>;
  selectColumns: Array<SelectColumn>;
  whereColumns: Array<WhereColumn>;
}