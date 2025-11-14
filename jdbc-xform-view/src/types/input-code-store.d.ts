
type InputStore = {
  scripts: Array<Script>;
  script: Script;
  setScript: (script: Script) => void;
  addScript: (newScript: Script) => void;
  removeScript: (id: string) => void;
  editScript: (id: string, newScript: Script) => void;
  resetScripts: () => void;
  resetScript: () => void;
};

type Script = {
  id: string;
  description: string;
  sqlScript: string;
  crudType: CrudType;
  setting: Setting;
  entities: Array<Entity>;
  selectColumns: Array<SelectColumn>;
  whereColumns: Array<WhereColumn>;
};

type SelectColumn = {
  column: string;
  alias: string;
}

type WhereColumn = {
  column: string;
  trimValue: TrimType;
  trimColumn: TrimType;
  like: LikeType;
  optional: boolean;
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