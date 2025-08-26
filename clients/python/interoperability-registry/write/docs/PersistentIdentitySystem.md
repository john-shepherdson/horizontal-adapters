# PersistentIdentitySystem


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**persistent_identity_entity_type** | **str** |  | [optional] 
**persistent_identity_entity_type_schemes** | **List[str]** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.persistent_identity_system import PersistentIdentitySystem

# TODO update the JSON string below
json = "{}"
# create an instance of PersistentIdentitySystem from a JSON string
persistent_identity_system_instance = PersistentIdentitySystem.from_json(json)
# print the JSON string representation of the object
print(PersistentIdentitySystem.to_json())

# convert the object into a dict
persistent_identity_system_dict = persistent_identity_system_instance.to_dict()
# create an instance of PersistentIdentitySystem from a dict
persistent_identity_system_from_dict = PersistentIdentitySystem.from_dict(persistent_identity_system_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


