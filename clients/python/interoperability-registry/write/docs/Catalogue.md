# Catalogue


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | 
**abbreviation** | **str** |  | 
**name** | **str** |  | 
**node** | **str** |  | [optional] 
**website** | **str** |  | 
**legal_entity** | **bool** |  | 
**legal_status** | **str** |  | [optional] 
**hosting_legal_entity** | **str** |  | [optional] 
**inclusion_criteria** | **str** |  | 
**validation_process** | **str** |  | 
**end_of_life** | **str** |  | 
**description** | **str** |  | 
**scope** | **str** |  | 
**logo** | **str** |  | 
**multimedia** | [**List[MultimediaPair]**](MultimediaPair.md) |  | [optional] 
**scientific_domains** | [**List[ServiceProviderDomain]**](ServiceProviderDomain.md) |  | [optional] 
**tags** | **List[str]** |  | [optional] 
**location** | [**ProviderLocation**](ProviderLocation.md) |  | 
**main_contact** | [**ProviderMainContact**](ProviderMainContact.md) |  | 
**public_contacts** | [**List[ProviderPublicContact]**](ProviderPublicContact.md) |  | 
**participating_countries** | **List[str]** |  | [optional] 
**affiliations** | **List[str]** |  | [optional] 
**networks** | **List[str]** |  | [optional] 
**users** | [**List[User]**](User.md) |  | 

## Example

```python
from interoperability_registry_python_client_write.models.catalogue import Catalogue

# TODO update the JSON string below
json = "{}"
# create an instance of Catalogue from a JSON string
catalogue_instance = Catalogue.from_json(json)
# print the JSON string representation of the object
print(Catalogue.to_json())

# convert the object into a dict
catalogue_dict = catalogue_instance.to_dict()
# create an instance of Catalogue from a dict
catalogue_from_dict = Catalogue.from_dict(catalogue_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


