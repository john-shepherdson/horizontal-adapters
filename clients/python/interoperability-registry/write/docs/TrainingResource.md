# TrainingResource


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**title** | **str** |  | 
**node** | **str** |  | [optional] 
**resource_organisation** | **str** |  | 
**resource_providers** | **List[str]** |  | [optional] 
**authors** | **List[str]** |  | 
**url** | **str** |  | 
**url_type** | **str** |  | [optional] 
**eosc_related_services** | **List[str]** |  | [optional] 
**alternative_identifiers** | [**List[AlternativeIdentifier]**](AlternativeIdentifier.md) |  | [optional] 
**description** | **str** |  | [optional] 
**keywords** | **List[str]** |  | [optional] 
**license** | **str** |  | 
**access_rights** | **str** |  | 
**version_date** | **datetime** |  | 
**target_groups** | **List[str]** |  | 
**learning_resource_types** | **List[str]** |  | [optional] 
**learning_outcomes** | **List[str]** |  | 
**expertise_level** | **str** |  | 
**content_resource_types** | **List[str]** |  | [optional] 
**qualifications** | **List[str]** |  | [optional] 
**duration** | **str** |  | [optional] 
**languages** | **List[str]** |  | 
**geographical_availabilities** | **List[str]** |  | 
**scientific_domains** | [**List[ServiceProviderDomain]**](ServiceProviderDomain.md) |  | 
**contact** | [**ServiceMainContact**](ServiceMainContact.md) |  | 
**catalogue_id** | **str** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.training_resource import TrainingResource

# TODO update the JSON string below
json = "{}"
# create an instance of TrainingResource from a JSON string
training_resource_instance = TrainingResource.from_json(json)
# print the JSON string representation of the object
print(TrainingResource.to_json())

# convert the object into a dict
training_resource_dict = training_resource_instance.to_dict()
# create an instance of TrainingResource from a dict
training_resource_from_dict = TrainingResource.from_dict(training_resource_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


