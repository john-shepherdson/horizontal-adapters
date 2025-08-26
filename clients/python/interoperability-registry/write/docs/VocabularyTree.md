# VocabularyTree


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**vocabulary** | [**Vocabulary**](Vocabulary.md) |  | [optional] 
**children** | **List[object]** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.vocabulary_tree import VocabularyTree

# TODO update the JSON string below
json = "{}"
# create an instance of VocabularyTree from a JSON string
vocabulary_tree_instance = VocabularyTree.from_json(json)
# print the JSON string representation of the object
print(VocabularyTree.to_json())

# convert the object into a dict
vocabulary_tree_dict = vocabulary_tree_instance.to_dict()
# create an instance of VocabularyTree from a dict
vocabulary_tree_from_dict = VocabularyTree.from_dict(vocabulary_tree_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


