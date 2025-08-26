# Helpdesk


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**service_id** | **str** |  | [optional] 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**services** | **List[str]** |  | [optional] 
**helpdesk_type** | **str** |  | [optional] 
**support_groups** | **List[str]** |  | [optional] 
**organisation** | **str** |  | [optional] 
**emails** | **List[str]** |  | [optional] 
**agents** | **List[str]** |  | [optional] 
**signatures** | **List[str]** |  | [optional] 
**ticket_preservation** | **bool** |  | [optional] 
**webform** | **bool** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.helpdesk import Helpdesk

# TODO update the JSON string below
json = "{}"
# create an instance of Helpdesk from a JSON string
helpdesk_instance = Helpdesk.from_json(json)
# print the JSON string representation of the object
print(Helpdesk.to_json())

# convert the object into a dict
helpdesk_dict = helpdesk_instance.to_dict()
# create an instance of Helpdesk from a dict
helpdesk_from_dict = Helpdesk.from_dict(helpdesk_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


