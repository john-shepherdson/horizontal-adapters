# PagingMonitoring


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Monitoring]**](Monitoring.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_monitoring import PagingMonitoring

# TODO update the JSON string below
json = "{}"
# create an instance of PagingMonitoring from a JSON string
paging_monitoring_instance = PagingMonitoring.from_json(json)
# print the JSON string representation of the object
print(PagingMonitoring.to_json())

# convert the object into a dict
paging_monitoring_dict = paging_monitoring_instance.to_dict()
# create an instance of PagingMonitoring from a dict
paging_monitoring_from_dict = PagingMonitoring.from_dict(paging_monitoring_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


