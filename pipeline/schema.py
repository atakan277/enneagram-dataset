"""Enneagram tip/kanat/mizaç şeması."""
TYPES = {1:"İyimser/Islahçı",2:"Yardımsever",3:"Başarılı",4:"Duygusal",
         5:"Araştırmacı",6:"Sadık",7:"Neşeli",8:"Koruyucu",9:"Barışçıl"}
def wing(t): return f"{t-1 if t>1 else 9}-{t+1 if t<9 else 1}"
def temperament_for(t):
    return {1:"melankolik",2:"sanguin",3:"sanguin",4:"melankolik",5:"flegmatik",
            6:"melankolik",7:"sanguin",8:"kolerik",9:"flegmatik"}[t]
