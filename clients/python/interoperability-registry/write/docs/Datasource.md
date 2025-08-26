# Datasource


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**service_id** | **str** |  | 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**submission_policy_url** | **str** |  | [optional] 
**preservation_policy_url** | **str** |  | [optional] 
**version_control** | **bool** |  | [optional] 
**persistent_identity_systems** | [**List[PersistentIdentitySystem]**](PersistentIdentitySystem.md) |  | [optional] 
**jurisdiction** | **str** |  | 
**datasource_classification** | **str** |  | 
**research_entity_types** | **List[str]** |  | 
**thematic** | **bool** |  | 
**research_product_licensings** | [**List[ResearchProductLicensing]**](ResearchProductLicensing.md) |  | [optional] 
**research_product_access_policies** | **List[str]** |  | [optional] 
**research_product_metadata_licensing** | [**ResearchProductMetadataLicensing**](ResearchProductMetadataLicensing.md) |  | [optional] 
**research_product_metadata_access_policies** | **List[str]** |  | [optional] 
**harvestable** | **bool** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.datasource import Datasource

# TODO update the JSON string below
json = "{}"
# create an instance of Datasource from a JSON string
datasource_instance = Datasource.from_json(json)
# print the JSON string representation of the object
print(Datasource.to_json())

# convert the object into a dict
datasource_dict = datasource_instance.to_dict()
# create an instance of Datasource from a dict
datasource_from_dict = Datasource.from_dict(datasource_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


