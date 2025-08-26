# PagingAdapter


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Adapter]**](Adapter.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_adapter import PagingAdapter

# TODO update the JSON string below
json = "{}"
# create an instance of PagingAdapter from a JSON string
paging_adapter_instance = PagingAdapter.from_json(json)
# print the JSON string representation of the object
print(PagingAdapter.to_json())

# convert the object into a dict
paging_adapter_dict = paging_adapter_instance.to_dict()
# create an instance of PagingAdapter from a dict
paging_adapter_from_dict = PagingAdapter.from_dict(paging_adapter_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


