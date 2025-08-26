# PagingTrainingResource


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
from interoperability_registry_python_client_write.models.paging_training_resource import PagingTrainingResource

# TODO update the JSON string below
json = "{}"
# create an instance of PagingTrainingResource from a JSON string
paging_training_resource_instance = PagingTrainingResource.from_json(json)
# print the JSON string representation of the object
print(PagingTrainingResource.to_json())

# convert the object into a dict
paging_training_resource_dict = paging_training_resource_instance.to_dict()
# create an instance of PagingTrainingResource from a dict
paging_training_resource_from_dict = PagingTrainingResource.from_dict(paging_training_resource_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


