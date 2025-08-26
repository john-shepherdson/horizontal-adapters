# UseCasesPair


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**use_case_url** | **str** |  | 
**use_case_name** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.use_cases_pair import UseCasesPair

# TODO update the JSON string below
json = "{}"
# create an instance of UseCasesPair from a JSON string
use_cases_pair_instance = UseCasesPair.from_json(json)
# print the JSON string representation of the object
print(UseCasesPair.to_json())

# convert the object into a dict
use_cases_pair_dict = use_cases_pair_instance.to_dict()
# create an instance of UseCasesPair from a dict
use_cases_pair_from_dict = UseCasesPair.from_dict(use_cases_pair_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


