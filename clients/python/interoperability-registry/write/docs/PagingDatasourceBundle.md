# PagingDatasourceBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[DatasourceBundle]**](DatasourceBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_datasource_bundle import PagingDatasourceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingDatasourceBundle from a JSON string
paging_datasource_bundle_instance = PagingDatasourceBundle.from_json(json)
# print the JSON string representation of the object
print(PagingDatasourceBundle.to_json())

# convert the object into a dict
paging_datasource_bundle_dict = paging_datasource_bundle_instance.to_dict()
# create an instance of PagingDatasourceBundle from a dict
paging_datasource_bundle_from_dict = PagingDatasourceBundle.from_dict(paging_datasource_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


