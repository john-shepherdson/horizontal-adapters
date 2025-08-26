# MonitoringStatus


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**var_date** | **str** |  | [optional] 
**availability** | **str** |  | [optional] 
**reliability** | **str** |  | [optional] 
**unknown** | **str** |  | [optional] 
**uptime** | **str** |  | [optional] 
**downtime** | **str** |  | [optional] 
**timestamp** | **str** |  | [optional] 
**value** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.monitoring_status import MonitoringStatus

# TODO update the JSON string below
json = "{}"
# create an instance of MonitoringStatus from a JSON string
monitoring_status_instance = MonitoringStatus.from_json(json)
# print the JSON string representation of the object
print(MonitoringStatus.to_json())

# convert the object into a dict
monitoring_status_dict = monitoring_status_instance.to_dict()
# create an instance of MonitoringStatus from a dict
monitoring_status_from_dict = MonitoringStatus.from_dict(monitoring_status_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


