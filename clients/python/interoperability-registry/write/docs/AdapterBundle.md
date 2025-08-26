# AdapterBundle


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
**audit_state** | **str** |  | [optional] 
**id** | **str** |  | [optional] 
**adapter** | [**Adapter**](Adapter.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.adapter_bundle import AdapterBundle

# TODO update the JSON string below
json = "{}"
# create an instance of AdapterBundle from a JSON string
adapter_bundle_instance = AdapterBundle.from_json(json)
# print the JSON string representation of the object
print(AdapterBundle.to_json())

# convert the object into a dict
adapter_bundle_dict = adapter_bundle_instance.to_dict()
# create an instance of AdapterBundle from a dict
adapter_bundle_from_dict = AdapterBundle.from_dict(adapter_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


