import { http } from "../config/http";
import { BASE_URL } from "../config/urls";
import { AxiosResponse } from "axios";

export const convertToApiCode = async (script: ScriptRequest, setting: Setting) => {
    const response: AxiosResponse<ApiResponse<TransformOutput>> = await http.post(BASE_URL + "codes/transformations/sql2code", {
    value:  {
        script: script.script,
        crudType: script.crudType,
        description: script.description,
        entities: script.entities,
        whereColumns: script.whereColumns,
        selectColumns: script.selectColumns
    },
    setting: setting});
    if (response.status == 200) {
        if (response.data.data) {
            console.log(response.data.data);
            return response.data.data;
        }
    }
}
export const convertToApiCodeEntity = async (entity: EntityInput, setting: Setting) => {
     const apiCodes = await http.post(BASE_URL + "entities/transformations/entity2xml", {
        value:  {
            entity: entity
        },
        setting: setting});
    return apiCodes;
}