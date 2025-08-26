# CreatorAffiliationInfo


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**affiliation** | **str** |  | [optional] 
**affiliation_identifier** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.creator_affiliation_info import CreatorAffiliationInfo

# TODO update the JSON string below
json = "{}"
# create an instance of CreatorAffiliationInfo from a JSON string
creator_affiliation_info_instance = CreatorAffiliationInfo.from_json(json)
# print the JSON string representation of the object
print(CreatorAffiliationInfo.to_json())

# convert the object into a dict
creator_affiliation_info_dict = creator_affiliation_info_instance.to_dict()
# create an instance of CreatorAffiliationInfo from a dict
creator_affiliation_info_from_dict = CreatorAffiliationInfo.from_dict(creator_affiliation_info_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


