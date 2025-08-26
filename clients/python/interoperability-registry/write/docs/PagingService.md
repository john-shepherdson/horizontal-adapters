# PagingService


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Service]**](Service.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_service import PagingService

# TODO update the JSON string below
json = "{}"
# create an instance of PagingService from a JSON string
paging_service_instance = PagingService.from_json(json)
# print the JSON string representation of the object
print(PagingService.to_json())

# convert the object into a dict
paging_service_dict = paging_service_instance.to_dict()
# create an instance of PagingService from a dict
paging_service_from_dict = PagingService.from_dict(paging_service_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


