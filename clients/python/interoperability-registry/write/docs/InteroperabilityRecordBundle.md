# InteroperabilityRecordBundle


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
**interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.interoperability_record_bundle import InteroperabilityRecordBundle

# TODO update the JSON string below
json = "{}"
# create an instance of InteroperabilityRecordBundle from a JSON string
interoperability_record_bundle_instance = InteroperabilityRecordBundle.from_json(json)
# print the JSON string representation of the object
print(InteroperabilityRecordBundle.to_json())

# convert the object into a dict
interoperability_record_bundle_dict = interoperability_record_bundle_instance.to_dict()
# create an instance of InteroperabilityRecordBundle from a dict
interoperability_record_bundle_from_dict = InteroperabilityRecordBundle.from_dict(interoperability_record_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


