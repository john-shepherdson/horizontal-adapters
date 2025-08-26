# ResourceInteroperabilityRecordBundle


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
**resource_interoperability_record** | [**ResourceInteroperabilityRecord**](ResourceInteroperabilityRecord.md) |  | [optional] 
**id** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.resource_interoperability_record_bundle import ResourceInteroperabilityRecordBundle

# TODO update the JSON string below
json = "{}"
# create an instance of ResourceInteroperabilityRecordBundle from a JSON string
resource_interoperability_record_bundle_instance = ResourceInteroperabilityRecordBundle.from_json(json)
# print the JSON string representation of the object
print(ResourceInteroperabilityRecordBundle.to_json())

# convert the object into a dict
resource_interoperability_record_bundle_dict = resource_interoperability_record_bundle_instance.to_dict()
# create an instance of ResourceInteroperabilityRecordBundle from a dict
resource_interoperability_record_bundle_from_dict = ResourceInteroperabilityRecordBundle.from_dict(resource_interoperability_record_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


