# DatasourceBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**metadata** | [**Metadata**](Metadata.md) |  | [optional] 
**active** | **bool** |  | [optional] 
**suspended** | **bool** |  | [optional] 
**draft** | **bool** |  | [optional] 
**identifiers** | [**Identifiers**](Identifiers.md) |  | [optional] 
**migration_status** | [**MigrationStatus**](MigrationStatus.md) |  | [optional] 
**logging_info** | [**List[LoggingInfo]**](LoggingInfo.md) |  | [optional] 
**latest_audit_info** | [**LoggingInfo**](LoggingInfo.md) |  | [optional] 
**latest_onboarding_info** | [**LoggingInfo**](LoggingInfo.md) |  | [optional] 
**latest_update_info** | [**LoggingInfo**](LoggingInfo.md) |  | [optional] 
**status** | **str** |  | [optional] 
**original_open_aireid** | **str** |  | [optional] 
**id** | **str** |  | [optional] 
**datasource** | [**Datasource**](Datasource.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.datasource_bundle import DatasourceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of DatasourceBundle from a JSON string
datasource_bundle_instance = DatasourceBundle.from_json(json)
# print the JSON string representation of the object
print(DatasourceBundle.to_json())

# convert the object into a dict
datasource_bundle_dict = datasource_bundle_instance.to_dict()
# create an instance of DatasourceBundle from a dict
datasource_bundle_from_dict = DatasourceBundle.from_dict(datasource_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


