# ProviderBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**metadata** | [**Metadata**](Metadata.md) |  | [optional] 
**active** | **bool** |  | [optional] 
**suspended** | **bool** |  | [optional] 
**draft** | **bool** |  | [optional] 
**identifiers** | [**Identifiers**](Identifiers.md) |  | [optional] 
**migration_status** | [**MigrationStatus**](MigrationStatus.md) |  | [optional] 
**logging_info** | [**List[LoggingInfo]**](LoggingInfo.md) |  | [optional] 
**latest_audit_info** | [**LoggingInfo**](LoggingInfo.md) |  | [optional] 
**latest_onboarding_info** | [**LoggingInfo**](LoggingInfo.md) |  | [optional] 
**latest_update_info** | [**LoggingInfo**](LoggingInfo.md) |  | [optional] 
**status** | **str** |  | [optional] 
**template_status** | **str** |  | [optional] 
**audit_state** | **str** |  | [optional] 
**transfer_contact_information** | [**List[ContactInfoTransfer]**](ContactInfoTransfer.md) |  | [optional] 
**id** | **str** |  | [optional] 
**provider** | [**Provider**](Provider.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.provider_bundle import ProviderBundle

# TODO update the JSON string below
json = "{}"
# create an instance of ProviderBundle from a JSON string
provider_bundle_instance = ProviderBundle.from_json(json)
# print the JSON string representation of the object
print(ProviderBundle.to_json())

# convert the object into a dict
provider_bundle_dict = provider_bundle_instance.to_dict()
# create an instance of ProviderBundle from a dict
provider_bundle_from_dict = ProviderBundle.from_dict(provider_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


