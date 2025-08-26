# PagingCatalogue


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Catalogue]**](Catalogue.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_catalogue import PagingCatalogue

# TODO update the JSON string below
json = "{}"
# create an instance of PagingCatalogue from a JSON string
paging_catalogue_instance = PagingCatalogue.from_json(json)
# print the JSON string representation of the object
print(PagingCatalogue.to_json())

# convert the object into a dict
paging_catalogue_dict = paging_catalogue_instance.to_dict()
# create an instance of PagingCatalogue from a dict
paging_catalogue_from_dict = PagingCatalogue.from_dict(paging_catalogue_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


