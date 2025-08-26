# PagingMonitoringBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[MonitoringBundle]**](MonitoringBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_monitoring_bundle import PagingMonitoringBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingMonitoringBundle from a JSON string
paging_monitoring_bundle_instance = PagingMonitoringBundle.from_json(json)
# print the JSON string representation of the object
print(PagingMonitoringBundle.to_json())

# convert the object into a dict
paging_monitoring_bundle_dict = paging_monitoring_bundle_instance.to_dict()
# create an instance of PagingMonitoringBundle from a dict
paging_monitoring_bundle_from_dict = PagingMonitoringBundle.from_dict(paging_monitoring_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


