# EOSCIFGuidelines


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**pid** | **str** |  | [optional] 
**label** | **str** |  | [optional] 
**url** | **str** |  | [optional] 
**semantic_relationship** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.eoscif_guidelines import EOSCIFGuidelines

# TODO update the JSON string below
json = "{}"
# create an instance of EOSCIFGuidelines from a JSON string
eoscif_guidelines_instance = EOSCIFGuidelines.from_json(json)
# print the JSON string representation of the object
print(EOSCIFGuidelines.to_json())

# convert the object into a dict
eoscif_guidelines_dict = eoscif_guidelines_instance.to_dict()
# create an instance of EOSCIFGuidelines from a dict
eoscif_guidelines_from_dict = EOSCIFGuidelines.from_dict(eoscif_guidelines_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


