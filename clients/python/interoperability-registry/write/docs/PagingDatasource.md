# PagingDatasource


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Datasource]**](Datasource.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_datasource import PagingDatasource

# TODO update the JSON string below
json = "{}"
# create an instance of PagingDatasource from a JSON string
paging_datasource_instance = PagingDatasource.from_json(json)
# print the JSON string representation of the object
print(PagingDatasource.to_json())

# convert the object into a dict
paging_datasource_dict = paging_datasource_instance.to_dict()
# create an instance of PagingDatasource from a dict
paging_datasource_from_dict = PagingDatasource.from_dict(paging_datasource_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


