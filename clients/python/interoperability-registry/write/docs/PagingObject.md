# PagingObject


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | **List[object]** |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_object import PagingObject

# TODO update the JSON string below
json = "{}"
# create an instance of PagingObject from a JSON string
paging_object_instance = PagingObject.from_json(json)
# print the JSON string representation of the object
print(PagingObject.to_json())

# convert the object into a dict
paging_object_dict = paging_object_instance.to_dict()
# create an instance of PagingObject from a dict
paging_object_from_dict = PagingObject.from_dict(paging_object_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


