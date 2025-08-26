# Vocabulary


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**name** | **str** |  | [optional] 
**description** | **str** |  | [optional] 
**parent_id** | **str** |  | [optional] 
**type** | **str** |  | [optional] 
**extras** | **Dict[str, str]** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.vocabulary import Vocabulary

# TODO update the JSON string below
json = "{}"
# create an instance of Vocabulary from a JSON string
vocabulary_instance = Vocabulary.from_json(json)
# print the JSON string representation of the object
print(Vocabulary.to_json())

# convert the object into a dict
vocabulary_dict = vocabulary_instance.to_dict()
# create an instance of Vocabulary from a dict
vocabulary_from_dict = Vocabulary.from_dict(vocabulary_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


