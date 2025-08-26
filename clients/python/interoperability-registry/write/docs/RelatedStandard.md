# RelatedStandard


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**related_standard_identifier** | **str** |  | [optional] 
**related_standard_uri** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.related_standard import RelatedStandard

# TODO update the JSON string below
json = "{}"
# create an instance of RelatedStandard from a JSON string
related_standard_instance = RelatedStandard.from_json(json)
# print the JSON string representation of the object
print(RelatedStandard.to_json())

# convert the object into a dict
related_standard_dict = related_standard_instance.to_dict()
# create an instance of RelatedStandard from a dict
related_standard_from_dict = RelatedStandard.from_dict(related_standard_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


