# ConfigurationTemplateInstanceBundle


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
**id** | **str** |  | [optional] 
**configuration_template_instance** | [**ConfigurationTemplateInstance**](ConfigurationTemplateInstance.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.configuration_template_instance_bundle import ConfigurationTemplateInstanceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of ConfigurationTemplateInstanceBundle from a JSON string
configuration_template_instance_bundle_instance = ConfigurationTemplateInstanceBundle.from_json(json)
# print the JSON string representation of the object
print(ConfigurationTemplateInstanceBundle.to_json())

# convert the object into a dict
configuration_template_instance_bundle_dict = configuration_template_instance_bundle_instance.to_dict()
# create an instance of ConfigurationTemplateInstanceBundle from a dict
configuration_template_instance_bundle_from_dict = ConfigurationTemplateInstanceBundle.from_dict(configuration_template_instance_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


