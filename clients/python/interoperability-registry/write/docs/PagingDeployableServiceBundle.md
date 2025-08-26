# PagingDeployableServiceBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[DeployableServiceBundle]**](DeployableServiceBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_deployable_service_bundle import PagingDeployableServiceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingDeployableServiceBundle from a JSON string
paging_deployable_service_bundle_instance = PagingDeployableServiceBundle.from_json(json)
# print the JSON string representation of the object
print(PagingDeployableServiceBundle.to_json())

# convert the object into a dict
paging_deployable_service_bundle_dict = paging_deployable_service_bundle_instance.to_dict()
# create an instance of PagingDeployableServiceBundle from a dict
paging_deployable_service_bundle_from_dict = PagingDeployableServiceBundle.from_dict(paging_deployable_service_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


