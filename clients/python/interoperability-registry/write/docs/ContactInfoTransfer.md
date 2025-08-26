# ContactInfoTransfer


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**email** | **str** |  | [optional] 
**accepted_transfer** | **bool** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.contact_info_transfer import ContactInfoTransfer

# TODO update the JSON string below
json = "{}"
# create an instance of ContactInfoTransfer from a JSON string
contact_info_transfer_instance = ContactInfoTransfer.from_json(json)
# print the JSON string representation of the object
print(ContactInfoTransfer.to_json())

# convert the object into a dict
contact_info_transfer_dict = contact_info_transfer_instance.to_dict()
# create an instance of ContactInfoTransfer from a dict
contact_info_transfer_from_dict = ContactInfoTransfer.from_dict(contact_info_transfer_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


