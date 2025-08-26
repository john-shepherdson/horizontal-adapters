# PagingTrainingResourceBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[TrainingResourceBundle]**](TrainingResourceBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_training_resource_bundle import PagingTrainingResourceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingTrainingResourceBundle from a JSON string
paging_training_resource_bundle_instance = PagingTrainingResourceBundle.from_json(json)
# print the JSON string representation of the object
print(PagingTrainingResourceBundle.to_json())

# convert the object into a dict
paging_training_resource_bundle_dict = paging_training_resource_bundle_instance.to_dict()
# create an instance of PagingTrainingResourceBundle from a dict
paging_training_resource_bundle_from_dict = PagingTrainingResourceBundle.from_dict(paging_training_resource_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


