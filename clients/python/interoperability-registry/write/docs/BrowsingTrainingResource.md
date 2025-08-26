# BrowsingTrainingResource


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[TrainingResource]**](TrainingResource.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.browsing_training_resource import BrowsingTrainingResource

# TODO update the JSON string below
json = "{}"
# create an instance of BrowsingTrainingResource from a JSON string
browsing_training_resource_instance = BrowsingTrainingResource.from_json(json)
# print the JSON string representation of the object
print(BrowsingTrainingResource.to_json())

# convert the object into a dict
browsing_training_resource_dict = browsing_training_resource_instance.to_dict()
# create an instance of BrowsingTrainingResource from a dict
browsing_training_resource_from_dict = BrowsingTrainingResource.from_dict(browsing_training_resource_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


