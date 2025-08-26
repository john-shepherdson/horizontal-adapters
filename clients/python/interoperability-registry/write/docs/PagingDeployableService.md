# PagingDeployableService


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[DeployableService]**](DeployableService.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_deployable_service import PagingDeployableService

# TODO update the JSON string below
json = "{}"
# create an instance of PagingDeployableService from a JSON string
paging_deployable_service_instance = PagingDeployableService.from_json(json)
# print the JSON string representation of the object
print(PagingDeployableService.to_json())

# convert the object into a dict
paging_deployable_service_dict = paging_deployable_service_instance.to_dict()
# create an instance of PagingDeployableService from a dict
paging_deployable_service_from_dict = PagingDeployableService.from_dict(paging_deployable_service_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


