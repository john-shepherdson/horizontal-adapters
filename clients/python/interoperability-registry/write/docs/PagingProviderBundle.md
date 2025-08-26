# PagingProviderBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ProviderBundle]**](ProviderBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_provider_bundle import PagingProviderBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingProviderBundle from a JSON string
paging_provider_bundle_instance = PagingProviderBundle.from_json(json)
# print the JSON string representation of the object
print(PagingProviderBundle.to_json())

# convert the object into a dict
paging_provider_bundle_dict = paging_provider_bundle_instance.to_dict()
# create an instance of PagingProviderBundle from a dict
paging_provider_bundle_from_dict = PagingProviderBundle.from_dict(paging_provider_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


