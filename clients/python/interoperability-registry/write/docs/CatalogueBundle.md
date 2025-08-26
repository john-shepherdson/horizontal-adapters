# CatalogueBundle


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
**audit_state** | **str** |  | [optional] 
**transfer_contact_information** | [**List[ContactInfoTransfer]**](ContactInfoTransfer.md) |  | [optional] 
**catalogue** | [**Catalogue**](Catalogue.md) |  | [optional] 
**id** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.catalogue_bundle import CatalogueBundle

# TODO update the JSON string below
json = "{}"
# create an instance of CatalogueBundle from a JSON string
catalogue_bundle_instance = CatalogueBundle.from_json(json)
# print the JSON string representation of the object
print(CatalogueBundle.to_json())

# convert the object into a dict
catalogue_bundle_dict = catalogue_bundle_instance.to_dict()
# create an instance of CatalogueBundle from a dict
catalogue_bundle_from_dict = CatalogueBundle.from_dict(catalogue_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


