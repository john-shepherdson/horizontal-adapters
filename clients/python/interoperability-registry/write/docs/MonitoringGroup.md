# MonitoringGroup


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**service_type** | **str** |  | [optional] 
**endpoint** | **str** |  | [optional] 
**metrics** | [**List[Metric]**](Metric.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.monitoring_group import MonitoringGroup

# TODO update the JSON string below
json = "{}"
# create an instance of MonitoringGroup from a JSON string
monitoring_group_instance = MonitoringGroup.from_json(json)
# print the JSON string representation of the object
print(MonitoringGroup.to_json())

# convert the object into a dict
monitoring_group_dict = monitoring_group_instance.to_dict()
# create an instance of MonitoringGroup from a dict
monitoring_group_from_dict = MonitoringGroup.from_dict(monitoring_group_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


