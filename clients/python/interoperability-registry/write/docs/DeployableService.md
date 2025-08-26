# DeployableService


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**name** | **str** |  | 
**acronym** | **str** |  | [optional] 
**resource_organisation** | **str** |  | 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**url** | **str** |  | 
**scientific_domains** | [**List[ServiceProviderDomain]**](ServiceProviderDomain.md) |  | [optional] 
**tags** | **List[str]** |  | [optional] 
**creators** | [**List[Creator]**](Creator.md) |  | 
**description** | **str** |  | [optional] 
**tagline** | **str** |  | [optional] 
**logo** | **str** |  | [optional] 
**version** | **str** |  | 
**last_update** | **datetime** |  | [optional] 
**software_license** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.deployable_service import DeployableService

# TODO update the JSON string below
json = "{}"
# create an instance of DeployableService from a JSON string
deployable_service_instance = DeployableService.from_json(json)
# print the JSON string representation of the object
print(DeployableService.to_json())

# convert the object into a dict
deployable_service_dict = deployable_service_instance.to_dict()
# create an instance of DeployableService from a dict
deployable_service_from_dict = DeployableService.from_dict(deployable_service_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


