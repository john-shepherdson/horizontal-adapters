# Provider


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
**alternative_identifiers** | [**List[AlternativeIdentifier]**](AlternativeIdentifier.md) |  | [optional] 
**description** | **str** |  | 
**logo** | **str** |  | 
**multimedia** | [**List[MultimediaPair]**](MultimediaPair.md) |  | [optional] 
**scientific_domains** | [**List[ServiceProviderDomain]**](ServiceProviderDomain.md) |  | [optional] 
**tags** | **List[str]** |  | [optional] 
**structure_types** | **List[str]** |  | [optional] 
**location** | [**ProviderLocation**](ProviderLocation.md) |  | 
**main_contact** | [**ProviderMainContact**](ProviderMainContact.md) |  | 
**public_contacts** | [**List[ProviderPublicContact]**](ProviderPublicContact.md) |  | 
**life_cycle_status** | **str** |  | [optional] 
**certifications** | **List[str]** |  | [optional] 
**participating_countries** | **List[str]** |  | [optional] 
**affiliations** | **List[str]** |  | [optional] 
**networks** | **List[str]** |  | [optional] 
**catalogue_id** | **str** |  | 
**esfri_domains** | **List[str]** |  | [optional] 
**esfri_type** | **str** |  | [optional] 
**meril_scientific_domains** | [**List[ProviderMerilDomain]**](ProviderMerilDomain.md) |  | [optional] 
**areas_of_activity** | **List[str]** |  | [optional] 
**societal_grand_challenges** | **List[str]** |  | [optional] 
**national_roadmaps** | **List[str]** |  | [optional] 
**users** | [**List[User]**](User.md) |  | 

## Example

```python
from interoperability_registry_python_client_write.models.provider import Provider

# TODO update the JSON string below
json = "{}"
# create an instance of Provider from a JSON string
provider_instance = Provider.from_json(json)
# print the JSON string representation of the object
print(Provider.to_json())

# convert the object into a dict
provider_dict = provider_instance.to_dict()
# create an instance of Provider from a dict
provider_from_dict = Provider.from_dict(provider_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


