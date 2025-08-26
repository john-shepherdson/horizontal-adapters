# MonitoringBundle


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
**monitoring** | [**Monitoring**](Monitoring.md) |  | [optional] 
**id** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.monitoring_bundle import MonitoringBundle

# TODO update the JSON string below
json = "{}"
# create an instance of MonitoringBundle from a JSON string
monitoring_bundle_instance = MonitoringBundle.from_json(json)
# print the JSON string representation of the object
print(MonitoringBundle.to_json())

# convert the object into a dict
monitoring_bundle_dict = monitoring_bundle_instance.to_dict()
# create an instance of MonitoringBundle from a dict
monitoring_bundle_from_dict = MonitoringBundle.from_dict(monitoring_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


