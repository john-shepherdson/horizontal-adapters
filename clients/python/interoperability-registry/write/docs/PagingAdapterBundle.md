# PagingAdapterBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[AdapterBundle]**](AdapterBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_adapter_bundle import PagingAdapterBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingAdapterBundle from a JSON string
paging_adapter_bundle_instance = PagingAdapterBundle.from_json(json)
# print the JSON string representation of the object
print(PagingAdapterBundle.to_json())

# convert the object into a dict
paging_adapter_bundle_dict = paging_adapter_bundle_instance.to_dict()
# create an instance of PagingAdapterBundle from a dict
paging_adapter_bundle_from_dict = PagingAdapterBundle.from_dict(paging_adapter_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


