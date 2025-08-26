# PagingVocabulary


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Vocabulary]**](Vocabulary.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_vocabulary import PagingVocabulary

# TODO update the JSON string below
json = "{}"
# create an instance of PagingVocabulary from a JSON string
paging_vocabulary_instance = PagingVocabulary.from_json(json)
# print the JSON string representation of the object
print(PagingVocabulary.to_json())

# convert the object into a dict
paging_vocabulary_dict = paging_vocabulary_instance.to_dict()
# create an instance of PagingVocabulary from a dict
paging_vocabulary_from_dict = PagingVocabulary.from_dict(paging_vocabulary_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


