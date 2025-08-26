# PagingResourceHistory


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ResourceHistory]**](ResourceHistory.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_resource_history import PagingResourceHistory

# TODO update the JSON string below
json = "{}"
# create an instance of PagingResourceHistory from a JSON string
paging_resource_history_instance = PagingResourceHistory.from_json(json)
# print the JSON string representation of the object
print(PagingResourceHistory.to_json())

# convert the object into a dict
paging_resource_history_dict = paging_resource_history_instance.to_dict()
# create an instance of PagingResourceHistory from a dict
paging_resource_history_from_dict = PagingResourceHistory.from_dict(paging_resource_history_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


