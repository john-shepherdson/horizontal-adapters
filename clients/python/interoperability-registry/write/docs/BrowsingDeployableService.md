# BrowsingDeployableService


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
from interoperability_registry_python_client_write.models.browsing_deployable_service import BrowsingDeployableService

# TODO update the JSON string below
json = "{}"
# create an instance of BrowsingDeployableService from a JSON string
browsing_deployable_service_instance = BrowsingDeployableService.from_json(json)
# print the JSON string representation of the object
print(BrowsingDeployableService.to_json())

# convert the object into a dict
browsing_deployable_service_dict = browsing_deployable_service_instance.to_dict()
# create an instance of BrowsingDeployableService from a dict
browsing_deployable_service_from_dict = BrowsingDeployableService.from_dict(browsing_deployable_service_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


