# PagingProvider


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Provider]**](Provider.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_provider import PagingProvider

# TODO update the JSON string below
json = "{}"
# create an instance of PagingProvider from a JSON string
paging_provider_instance = PagingProvider.from_json(json)
# print the JSON string representation of the object
print(PagingProvider.to_json())

# convert the object into a dict
paging_provider_dict = paging_provider_instance.to_dict()
# create an instance of PagingProvider from a dict
paging_provider_from_dict = PagingProvider.from_dict(paging_provider_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


